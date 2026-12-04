package edu.sust.iict;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameplayTest {
    private Shot shotAtPower(double power) {
        Shot shot = new Shot();
        shot.aim(480, 240);
        shot.press();
        shot.update(power * Shot.CHARGE_SECONDS);
        assertTrue(shot.release());
        return shot;
    }

    private BasketRule rule() {
        return new RimRule(480, 240, 104, 20);
    }

    @Test
    void idealShotScoresOnceAcrossSmallFrames() {
        Shot shot = shotAtPower(0.65);
        int crossings = 0;
        int score = 0;
        for (int frame = 0; frame < 240; frame++) {
            if (shot.update(1.0 / 120)) {
                crossings++;
                score += rule().points(shot.getX(), shot.getLandingY(), Basketball.RADIUS * 0.46);
            }
        }
        assertEquals(1, crossings);
        assertEquals(10, score);
        assertFalse(shot.isFlying());
        assertEquals(475, shot.getY());
        assertEquals(1, shot.getScale());
    }

    @Test
    void veryLowAndLowPowerShotsStayShortAndDoNotScore() {
        Shot ideal = shotAtPower(0.65);
        ideal.update(1.4);
        double idealScaleAtRim = ideal.getScale();
        double idealYAtRim = ideal.getY();

        for (double lowPower : new double[] {0.0, 0.05, 0.20, 0.30}) {
            Shot weak = shotAtPower(lowPower);
            assertTrue(weak.update(1.4));
            assertTrue(weak.getY() > idealYAtRim, "Weak shot should not reach hoop height");
            assertTrue(weak.getScale() > idealScaleAtRim, "Weak shot should shrink less than hoop shot");
            assertEquals(0, rule().points(weak.getX(), weak.getLandingY(), Basketball.RADIUS * 0.46));
        }
    }

    @Test
    void travelAndPerspectiveScaleProgressWithPower() {
        double[] powers = {0.05, 0.25, 0.45, 0.65};
        double previousY = Double.POSITIVE_INFINITY;
        double previousScale = Double.POSITIVE_INFINITY;

        for (double p : powers) {
            Shot s = shotAtPower(p);
            assertTrue(s.update(1.4));
            assertTrue(s.getY() < previousY, "Higher power should advance farther up the court (smaller Y)");
            assertTrue(s.getScale() < previousScale, "Higher power should reduce scale more");
            previousY = s.getY();
            previousScale = s.getScale();
        }
    }

    @Test
    void excessivePowerMissesAndResetsCleanly() {
        for (double highPower : new double[] {0.90, 1.0}) {
            Shot high = shotAtPower(highPower);
            assertTrue(high.update(1.4));
            assertEquals(0, rule().points(high.getX(), high.getLandingY(), Basketball.RADIUS * 0.46));
            high.update(0.6);
            assertFalse(high.isFlying());
        }
    }

    @Test
    void releaseWithoutPressAndRepeatedReleaseDoNothing() {
        Shot shot = new Shot();
        assertFalse(shot.release());
        shot.press();
        assertTrue(shot.release());
        assertFalse(shot.release());
        shot.press();
        assertFalse(shot.release());
    }

    @Test
    void repeatedPressDoesNotRestartChargeAndPowerCaps() {
        Shot shot = new Shot();
        shot.press();
        shot.update(0.7);
        shot.press();
        assertEquals(0.5, shot.getPower(), 0.00001);
        shot.update(50);
        assertEquals(1, shot.getPower());
    }

    @Test
    void largeFrameStillEmitsOneCrossingBeforeReset() {
        Shot shot = shotAtPower(0.65);
        assertTrue(shot.update(10));
        assertEquals(240, shot.getLandingY(), 0.00001);
        assertFalse(shot.update(0.01));
        assertFalse(shot.isFlying());
    }

    @Test
    void resetCancelsChargeOrFlight() {
        Shot shot = shotAtPower(0.65);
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

    @Test
    void invalidTimeDoesNotCorruptShot() {
        Shot shot = shotAtPower(0.65);
        for (double dt : new double[] {-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertFalse(shot.update(dt));
            assertEquals(0, shot.getTime());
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
}