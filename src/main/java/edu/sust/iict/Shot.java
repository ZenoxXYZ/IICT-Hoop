package edu.sust.iict;

// Owns charging and flight state independently of JavaFX.
public final class Shot {
    public static final double CHARGE_SECONDS = 1.4;
    public static final double POWER_ERROR = 90;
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

    public double getTime() { return time; }
    public double getX() { return flying ? 480 + (targetX - 480) * Math.min(1, time) : 480; }
    public double getLandingY() { return targetY + (0.65 - power) * POWER_ERROR; }
    public boolean isDescending() {
        return flying && (time >= 1 || getLandingY() - 475 - 760 + 1520 * time >= 0);
    }
    public double getY() {
        if (!flying) return 475;
        double t = Math.min(1, time);
        return 475 + (getLandingY() - 475) * t - 760 * t * (1 - t)
                + Math.max(0, time - 1) * 250;
    }
    public double getScale() { return flying ? 1 - 0.54 * Math.min(1, time) : 1; }

    public double getPower() { return power; }
    public boolean isFlying() { return flying; }
}
