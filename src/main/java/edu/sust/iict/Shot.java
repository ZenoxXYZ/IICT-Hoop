package edu.sust.iict;

// Owns charging and flight state independently of JavaFX.
public final class Shot {
    public static final double CHARGE_SECONDS = 1.4;
    public static final double POWER_ERROR = 90;
    private static final double START_X = 480;
    private static final double START_Y = 475;
    private static final double IDEAL_POWER = 0.65;
        private static final double MIN_REACH = 0.18;
        private static final double MAX_REACH = 1.15;
    private static final double ARC_HEIGHT = 760;
    private static final double POST_DROP = 250;
    private static final double MAX_SCALE_DROP = 0.54;
    private static final double SHORT_SHOT_WEIGHT = 0.55;
    private static final double BLEND_START_POWER = 0.10;
    private static final double BLEND_FULL_POWER = 0.52;

    private boolean charging;
    private boolean flying;
    private double power;
    private double time;
    private double targetX;
    private double targetY;

    public void aim(double x, double y) {
        targetX = x;
        targetY = y;
    }

    public void press() {
        if (!flying && !charging) {
            charging = true;
            power = 0;
        }
    }

    public boolean release() {
        if (!charging) return false;
        charging = false;
        flying = true;
        time = 0;
        return true;
    }

    public boolean update(double seconds) {
        if (!Double.isFinite(seconds) || seconds < 0) return false;
        if (charging) power = Math.min(1, power + seconds / CHARGE_SECONDS);
        if (flying) {
            double before = time;
            time += seconds / 1.4;
            if (before < 1 && time >= 1 && isDescending()) return true;
            if (time >= 1.35) reset();
        }
        return false;
    }

    public void reset() {
        charging = false;
        flying = false;
        power = 0;
        time = 0;
    }

    private double clampedPower() {
        return Math.min(1, Math.max(0, power));
    }

    private double reachFactor() {
        double p = clampedPower();
        double raw = MIN_REACH + ((1.0 - MIN_REACH) / IDEAL_POWER) * p;
        return Math.min(MAX_REACH, Math.max(MIN_REACH, raw));
    }

    private double landingBlend() {
        double p = clampedPower();
        double linear = (p - BLEND_START_POWER) / (BLEND_FULL_POWER - BLEND_START_POWER);
        double clamped = Math.min(1, Math.max(0, linear));
        return clamped * clamped;
    }

    public double getTime() { return time; }

    public double getX() {
        if (!flying) return START_X;
        double t = Math.min(1, time);
        return START_X + (targetX - START_X) * reachFactor() * t;
    }

    public double getLandingY() {
        double p = clampedPower();
        double reach = reachFactor();
        double shortY = START_Y - (START_Y - targetY) * reach * SHORT_SHOT_WEIGHT;
        double idealBandY = targetY + (IDEAL_POWER - p) * POWER_ERROR;
        double blend = landingBlend();
        return shortY * (1 - blend) + idealBandY * blend;
    }

    public boolean isDescending() {
        if (!flying) return false;
        if (time >= 1) return true;
        double reach = reachFactor();
        return (getLandingY() - START_Y) - ARC_HEIGHT * reach * (1 - 2 * time) >= 0;
    }

    public double getY() {
        if (!flying) return START_Y;
        double t = Math.min(1, time);
        double reach = reachFactor();
        return START_Y + (getLandingY() - START_Y) * t
                - ARC_HEIGHT * reach * t * (1 - t)
                + Math.max(0, time - 1) * POST_DROP * reach;
    }

    public double getScale() {
        if (!flying) return 1;
        double t = Math.min(1, time);
        return 1 - MAX_SCALE_DROP * reachFactor() * t;
    }

    public double getPower() { return power; }
    public boolean isFlying() { return flying; }
}