package edu.sust.iict;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameplayTest {
    @Test void realisticHoldTimesScoreButExtremesMiss() {
        for (double hold : new double[]{0.78, 0.85, 0.91, 1.0, 1.05}) {
            Shot shot = shot(hold / Shot.CHARGE_SECONDS);
            assertFalse(shot.isDescending());
            assertFalse(shot.update(0.7));
            assertTrue(shot.getY() < 240, "Ball must arc above the opening");
            assertTrue(shot.update(0.7));
            assertTrue(shot.isDescending());
            assertEquals(shot.getLandingY(), shot.getY(), 0.00001);
            assertEquals(10, rule().points(shot.getX(), shot.getY(), 17.48));
            assertFalse(shot.update(0.01));
        }
    }
    private Shot shot(double power) {
        Shot shot = new Shot();
        shot.aim(480, 240);
        shot.press();
        shot.update(power * Shot.CHARGE_SECONDS);
        assertTrue(shot.release());
        return shot;
    }

    private BasketRule rule() { return new RimRule(480, 240, 104, 20); }

    @Test void idealShotScoresOnceAcrossSmallFrames() {
        Shot shot = shot(0.65);
        int crossings = 0;
        int score = 0;
        for (int frame = 0; frame < 240; frame++) {
            if (shot.update(1.0 / 120)) {
                crossings++;
                score += rule().points(shot.getX(), shot.getLandingY(), 38 * 0.46);
            }
        }
        assertEquals(1, crossings);
        assertEquals(10, score);
        assertFalse(shot.isFlying());
        assertEquals(475, shot.getY());
        assertEquals(1, shot.getScale());
    }

    @Test void underAndOverchargedShotsMiss() {
        for (double power : new double[]{0, 0.3, 0.9, 1}) {
            Shot shot = shot(power);
            assertTrue(shot.update(1.4));
            assertEquals(0, rule().points(shot.getX(), shot.getLandingY(), 17.48));
        }
    }

    @Test void releaseWithoutPressAndRepeatedReleaseDoNothing() {
        Shot shot = new Shot();
        assertFalse(shot.release());
        shot.press();
        assertTrue(shot.release());
        assertFalse(shot.release());
        shot.press();
        assertFalse(shot.release());
    }

    @Test void repeatedPressDoesNotRestartChargeAndPowerCaps() {
        Shot shot = new Shot();
        shot.press();
        shot.update(0.7);
        shot.press();
        assertEquals(0.5, shot.getPower(), 0.00001);
        shot.update(50);
        assertEquals(1, shot.getPower());
    }

    @Test void largeFrameStillEmitsOneCrossingBeforeReset() {
        Shot shot = shot(0.65);
        assertTrue(shot.update(10));
        assertEquals(240, shot.getLandingY(), 0.00001);
        assertFalse(shot.update(0.01));
        assertFalse(shot.isFlying());
    }

    @Test void resetCancelsChargeOrFlight() {
        Shot shot = shot(0.65);
        shot.reset();
        assertFalse(shot.update(5));
        assertFalse(shot.isFlying());
        assertFalse(shot.release());
        assertEquals(0, shot.getPower());
        shot.press();
        shot.update(0.5);
        shot.reset();
        assertFalse(shot.release());
    }

    @Test void invalidTimeDoesNotCorruptShot() {
        Shot shot = shot(0.65);
        for (double time : new double[]{-1, Double.NaN, Double.POSITIVE_INFINITY})
            assertFalse(shot.update(time));
        assertEquals(0, shot.getTime());
    }

    @Test void rimChecksEdgesAndBallSize() {
        BasketRule rule = rule();
        assertEquals(10, rule.points(514, 250, 18));
        assertEquals(0, rule.points(514.01, 240, 18));
        assertEquals(0, rule.points(480, 250.01, 18));
        assertEquals(0, rule.points(480, 240, 53));
        assertEquals(0, rule.points(480, 240, -1));
        assertEquals(0, rule.points(Double.NaN, 240, 18));
    }

    @Test void allDurationsExpireWithFrameIndependentCountdown() {
        for (int duration : new int[]{30, 60, 90, 120}) {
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

    @Test void invalidDurationAndTimeAreRejected() {
        GameSession session = new GameSession();
        assertThrows(IllegalArgumentException.class, () -> session.start(45));
        session.start(30);
        session.update(-1);
        session.update(Double.NaN);
        session.update(Double.POSITIVE_INFINITY);
        assertEquals(30, session.getRemaining());
    }

    @Test void restartAndMenuClearStateAcrossRepeatedRounds() {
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

    @Test void expiryCancelsShotBeforeScoringAsInApplication() {
        GameSession session = new GameSession();
        session.start(30);
        session.update(29.5);
        Shot shot = shot(0.65);
        session.update(1.4);
        if (session.getState() != GameSession.State.PLAYING) shot.reset();
        else if (shot.update(1.4)) session.addPoints(rule().points(480, shot.getLandingY(), 17.48));
        assertEquals(0, session.getScore());
        assertFalse(shot.isFlying());
    }
}
