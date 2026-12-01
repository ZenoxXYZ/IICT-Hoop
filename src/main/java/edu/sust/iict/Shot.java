package edu.sust.iict;

// Owns charging and flight state independently of JavaFX.
public final class Shot {
    public static final double CHARGE_SECONDS = 1.4;
    private boolean charging;
    private boolean flying;
    private double power;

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
        return true;
    }

    public void update(double seconds) {
        if (charging) power = Math.min(1, power + seconds / CHARGE_SECONDS);
    }

    public double getPower() { return power; }
    public boolean isFlying() { return flying; }
}
