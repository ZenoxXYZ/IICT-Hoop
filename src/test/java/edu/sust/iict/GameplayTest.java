package edu.sust.iict;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameplayTest {
    private static final double START_Y = 475.0;
    private static final double RIM_Y = 240.0;
    private static final double IDEAL_DISPLACEMENT = START_Y - RIM_Y;

    private Shot shot(double power) {
        Shot shot = new Shot();
        shot.aim(480, RIM_Y);
        shot.press();
        shot.update(power * Shot.CHARGE_SECONDS);
        assertTrue(shot.release());
        return shot;
    }

    private BasketRule rule() {
        return new RimRule(480, RIM_Y, 104, 20);
    }

    private double maxDisplacementDuringFlight(double power) {
        Shot s = shot(power);
        double maxDisp = 0.0;
        int steps = 140;
        double dt = 1.4 / steps;
        for (int i = 0; i < steps; i++) {
            s.update(dt);
            if (s.isFlying()) {
                double disp = Math.max(0.0, START_Y - s.getY());
                if (disp > maxDisp) maxDisp = disp;
            }
        }
        return maxDisp;
    }

    @Test
    void realisticHoldTimesScoreButExtremesMiss() {
        for (double hold : new double[] {0.78, 0.85, 0.91, 1.0, 1.05}) {
            Shot s = shot(hold / Shot.CHARGE_SECONDS);
            assertFalse(s.isDescending());
            assertFalse(s.update(0.7));
            assertTrue(s.getY() < RIM_Y, "Ball must arc above the opening");
            assertTrue(s.update(0.7));
            assertTrue(s.isDescending());
            assertEquals(s.getLandingY(), s.getY(), 0.00001);
            assertEquals(10, rule().points(s.getX(), s.getY(), 17.48));
            assertFalse(s.update(0.01));
        }

        for (double missPower : new double[] {0.0, 0.25, 0.45, 0.9, 1.0}) {
            Shot miss = shot(missPower);
            assertTrue(miss.update(1.4));
            assertEquals(0, rule().points(miss.getX(), miss.getLandingY(), 17.48));
        }
    }

    @Test
    void idealShotScoresOnceAcrossSmallFrames() {
        Shot s = shot(0.65);
        int crossings = 0;
        int score = 0;
        for (int frame = 0; frame < 240; frame++) {
            if (s.update(1.0 / 120)) {
                crossings++;
                score += rule().points(s.getX(), s.getLandingY(), Basketball.RADIUS * 0.46);
            }
        }
        assertEquals(1, crossings);
        assertEquals(10, score);
        assertFalse(s.isFlying());
        assertEquals(START_Y, s.getY());
        assertEquals(1, s.getScale());
    }

    @Test
    void weakShotsStayShortInFinalAndPeakDisplacementAndScale() {
        Shot ideal = shot(0.65);
        ideal.update(1.4);
        double idealFinalDisp = START_Y - ideal.getY();
        double idealScaleAtOne = ideal.getScale();

        Shot p05 = shot(0.05);
        assertTrue(p05.update(1.4));
        double disp05 = START_Y - p05.getY();
        assertTrue(disp05 <= 0.20 * IDEAL_DISPLACEMENT, "5% power final displacement should be <= 20% of ideal");
        assertTrue(maxDisplacementDuringFlight(0.05) < idealFinalDisp * 0.65);
        assertTrue(p05.getScale() > idealScaleAtOne);
        assertEquals(0, rule().points(p05.getX(), p05.getLandingY(), 17.48));

        Shot p20 = shot(0.20);
        assertTrue(p20.update(1.4));
        double disp20 = START_Y - p20.getY();
        assertTrue(disp20 < 0.50 * IDEAL_DISPLACEMENT, "20% power should be substantially shorter than ideal");
        assertTrue(p20.getScale() > idealScaleAtOne);
        assertEquals(0, rule().points(p20.getX(), p20.getLandingY(), 17.48));

        Shot p30 = shot(0.30);
        assertTrue(p30.update(1.4));
        double disp30 = START_Y - p30.getY();
        assertTrue(disp30 < 0.60 * IDEAL_DISPLACEMENT, "30% power displacement should be below 60% of ideal");
        assertTrue(maxDisplacementDuringFlight(0.30) < idealFinalDisp);
        assertTrue(p30.getScale() > idealScaleAtOne);
        assertEquals(0, rule().points(p30.getX(), p30.getLandingY(), 17.48));
    }

    @Test
    void powerIncreasesDisplacementAndShrinkProgressively() {
        double[] powers = {0.05, 0.20, 0.30, 0.45, 0.65};
        double prevDisp = -1.0;
        double prevScale = Double.POSITIVE_INFINITY;

        for (double p : powers) {
            Shot s = shot(p);
            assertTrue(s.update(1.4));
            double disp = START_Y - s.getY();
            assertTrue(disp > prevDisp, "Higher power should increase forward displacement");
            assertTrue(s.getScale() < prevScale, "Higher power should shrink ball more");
            prevDisp = disp;
            prevScale = s.getScale();
        }
    }

    @Test
    void releaseWithoutPressAndRepeatedReleaseDoNothing() {
        Shot s = new Shot();
        assertFalse(s.release());
        s.press();
        assertTrue(s.release());
        assertFalse(s.release());
        s.press();
        assertFalse(s.release());
    }

    @Test
    void repeatedPressDoesNotRestartChargeAndPowerCaps() {
        Shot s = new Shot();
        s.press();
        s.update(0.7);
        s.press();
        assertEquals(0.5, s.getPower(), 0.00001);
        s.update(50);
        assertEquals(1, s.getPower());
    }

    @Test
    void largeFrameStillEmitsOneCrossingBeforeReset() {
        Shot s = shot(0.65);
        assertTrue(s.update(10));
        assertEquals(RIM_Y, s.getLandingY(), 0.00001);
        assertFalse(s.update(0.01));
        assertFalse(s.isFlying());
    }

    @Test
    void resetCancelsChargeOrFlight() {
        Shot s = shot(0.65);
        s.reset();
        assertFalse(s.update(5));
        assertFalse(s.isFlying());
        assertFalse(s.release());
        assertEquals(0, s.getPower());
        s.press();
        s.update(0.5);
        s.reset();
        assertFalse(s.release());
    }

    @Test
    void invalidTimeDoesNotCorruptShot() {
        Shot s = shot(0.65);
        for (double dt : new double[] {-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertFalse(s.update(dt));
            assertEquals(0, s.getTime());
        }
    }

    @Test
    void rimChecksEdgesAndBallSize() {
        BasketRule r = rule();
        assertEquals(10, r.points(514, 250, 18));
        assertEquals(0, r.points(514.01, 240, 18));
        assertEquals(0, r.points(480, 250.01, 18));
        assertEquals(0, r.points(480, 240, 53));
        assertEquals(0, r.points(480, 240, -1));
        assertEquals(0, r.points(Double.NaN, 240, 18));
    }

    @Test
    void allDurationsExpireWithFrameIndependentCountdown() {
        for (int duration : new int[] {30, 60, 90, 120}) {
            GameSession session = new GameSession();
            session.start(duration);
            session.update(0.25);
            session.update(0.75);
            assertEquals(duration - 1, session.getRemaining(), 0.00001);
            session.update(duration);
            assertEquals(GameSession.State.RESULTS, session.getState());
            assertEquals(0, session.getRemaining());
            session.addPoints(10);
            assertEquals(0, session.getScore());
        }
    }

    @Test
    void invalidDurationAndTimeAreRejected() {
        GameSession session = new GameSession();
        assertThrows(IllegalArgumentException.class, () -> session.start(45));
        session.start(30);
        session.update(-1);
        session.update(Double.NaN);
        session.update(Double.POSITIVE_INFINITY);
        assertEquals(30, session.getRemaining());
    }

    @Test
    void restartAndMenuClearStateAcrossRepeatedRounds() {
        GameSession session = new GameSession();
        for (int round = 0; round < 50; round++) {
            session.start(30);
            session.addPoints(10);
            session.update(30);
            assertEquals(10, session.getScore());
            session.start(session.getDuration());
            assertEquals(0, session.getScore());
            assertEquals(30, session.getRemaining());
            session.menu();
            session.addPoints(10);
            assertEquals(GameSession.State.MENU, session.getState());
            assertEquals(0, session.getScore());
        }
    }

    @Test
    void expiryCancelsShotBeforeScoringAsInApplication() {
        GameSession session = new GameSession();
        session.start(30);
        session.update(29.5);
        Shot s = shot(0.65);
        session.update(1.4);
        if (session.getState() != GameSession.State.PLAYING) s.reset();
        else if (s.update(1.4)) session.addPoints(rule().points(480, s.getLandingY(), 17.48));
        assertEquals(0, session.getScore());
        assertFalse(s.isFlying());
    }
}