package edu.sust.iict;

// Owns charging and flight state independently of JavaFX.
//
// How a shot works:
//   1. press()   -> start charging power (0 to 1 over CHARGE_SECONDS)
//   2. release() -> the ball flies; "time" goes 0 -> 1 along an arc
//   3. time > 1  -> the ball has reached the hoop height and keeps falling
//   4. time 1.35 -> the shot resets
public final class Shot {

    // ---- Public settings (used by other classes) ----
    public static final double CHARGE_SECONDS = 1.4;   // time to fill the power bar
    public static final double POWER_ERROR = 90;       // how far off the hoop a bad power lands (pixels)

    // ---- Where the ball starts ---- // ball er initial x and y position 
    private static final double START_X = 480;
    private static final double START_Y = 475;

    // ---- Flight settings ----
    private static final double FLIGHT_SECONDS = 1.4;  // how long the arc takes
    private static final double END_TIME = 1.35;       // flight time at which the shot resets
    private static final double ARC_HEIGHT = 760;      // how high the ball bounces up in its arc
    private static final double POST_DROP = 250;       // extra fall after passing the hoop
    private static final double MAX_SCALE_DROP = 0.54; // ball shrinks by up to 54% (looks farther away)

    // ---- Power settings ----
    private static final double IDEAL_POWER = 0.65;    // jei power e ball hoop e porar moto animation dibe
    private static final double MIN_REACH = 0.18;      // space button slightly click korle at least kototuk hieght jabe
    private static final double MAX_REACH = 2.15;      // reach can never go past this

    // ---- Landing height settings ----
    private static final double SHORT_SHOT_WEIGHT = 0.55; // how far a weak shot travels vertically
    private static final double BLEND_START_POWER = 0.10; // below this: purely "short shot" landing
    private static final double BLEND_FULL_POWER = 0.52;  // above this: purely "near the hoop" landing

    // ---- State ----
    private boolean charging;
    private boolean flying;
    private double power;    // 0 to 1
    private double time;     // flight progress: 0 = launch, 1 = reaches target, >1 = falling past it
    private double targetX;  // where the player aimed
    private double targetY;

    // ================== Controls ==================

    public void aim(double x, double y) {
        // ball ta jedike final target kore throw korbe, not really basket er position change hbe, 
        // just ball oi position e porbe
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

    // Call every frame. Returns true on the exact frame the ball reaches the hoop.
    public boolean update(double seconds) {
        if (!Double.isFinite(seconds) || seconds < 0) return false;

        if (charging) {
            power = Math.min(1, power + seconds / CHARGE_SECONDS);
        }

        if (flying) {
            double before = time;
            time += seconds / FLIGHT_SECONDS;

            if (before < 1 && time >= 1) return true; // just arrived at the hoop
            if (time >= END_TIME) reset();
        }
        return false;
    }

    public void reset() {
        charging = false;
        flying = false;
        power = 0;
        time = 0;
    }

    // ================== Helpers ==================

    // Linear blend: amount 0 gives a, amount 1 gives b.
    private static double mix(double a, double b, double amount) {
        return a * (1 - amount) + b * amount;
    }

    // Flight progress limited to the arc part (0 to 1).
    private double arcProgress() {
        return Math.min(1, time);
    }

    // How far the ball travels toward the target (more power = farther, capped). 
    // basically kotota jore throw korar por kotota dure druto gese
    private double reach() {
        double slope = (1.0 - MIN_REACH) / IDEAL_POWER;
        return Math.min(MAX_REACH, MIN_REACH + slope * power);
    }

    // 0 for weak shots, 1 for strong shots, smooth in between.
    private double landingBlend() {
        double linear = (power - BLEND_START_POWER) / (BLEND_FULL_POWER - BLEND_START_POWER);
        double clamped = Math.min(1, Math.max(0, linear));
        return clamped*clamped;
    }

    // ================== Ball position (read by the game each frame) ==================

    public double getX() {
        if (!flying) return START_X;
        return START_X + (targetX - START_X) * reach() * arcProgress();
    }

    // The height the ball lands at. Weak shots fall short of the target;
    // stronger shots land near the target, shifted by how far from ideal the power is.
    // ball ta finally kon point e locate kore
    public double getLandingY() {
        double shortShotY = START_Y - (START_Y - targetY) * reach() * SHORT_SHOT_WEIGHT;
        double nearHoopY = targetY + (IDEAL_POWER - power) * POWER_ERROR;
        return mix(shortShotY, nearHoopY, landingBlend());
    }

    public double getY() { // space chere deyar por frame by frame y er updated position
        if (!flying) return START_Y;

        double t = arcProgress();
        double straightLine = START_Y + (getLandingY() - START_Y) * t;   // start to landing
        double arcLift = ARC_HEIGHT * reach() * t * (1 - t);             // frame by frame ki poriman upore uthe
        double fallPastHoop = Math.max(0, time - 1) * POST_DROP * reach(); // extra drop after time 1

        return straightLine - arcLift + fallPastHoop; // as working with y axis, tai value baraile every frame by frame arc height constant thakbe but nicher dike
    }

    // Ball gets smaller as it flies away from the player.
    public double getScale() { // ball er size frame by frame
        if (!flying) return 1;
        return 1 - MAX_SCALE_DROP * reach() * arcProgress();
    }

    // True once the ball has passed the top of its arc and is moving down.
    public boolean isDescending() { // says j ball er current position koi
        if (!flying) return false;
        if (time >= 1) return true;

        // This is the up/down speed of the ball. 0 or more means moving down.
        double verticalSpeed = (getLandingY() - START_Y) - ARC_HEIGHT * reach() * (1 - 2 * time);
        return verticalSpeed >= 0;
    }

    // ================== Getters ==================

    public double getTime() { return time; }
    public double getPower() { return power; }
    public boolean isFlying() { return flying; }
}