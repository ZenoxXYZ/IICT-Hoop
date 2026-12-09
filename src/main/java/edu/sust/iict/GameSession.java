package edu.sust.iict;

// Owns round state; expiry cancels a pending shot before it can score.
public final class GameSession {
    public enum State { MENU, PLAYING, RESULTS }
    private State state = State.MENU;
    private int duration = 60;
    private double remaining;
    private int score;

    public void start(int seconds) {
        if (seconds != 30 && seconds != 60 && seconds != 90 && seconds != 120)
            throw new IllegalArgumentException("Choose 30, 60, 90 or 120 seconds");
        duration = seconds;  // round complete er por duration showing
        remaining = seconds; // playing state er duration 
        score = 0; // playing state er initial score
        state = State.PLAYING;
    }

    public void update(double seconds) {
        if (state != State.PLAYING || !Double.isFinite(seconds) || seconds < 0) return;
        remaining = Math.max(0, remaining - seconds);
        if (remaining == 0) state = State.RESULTS;
    }

    public void addPoints(int points) { // points indicates koto point kore add hbe
        if (state == State.PLAYING && points > 0) score += points;
    }

    public void menu() {
        state = State.MENU;
        remaining = 0;
        score = 0;
    }

    public State getState() { return state; }
    public int getDuration() { return duration; }
    public double getRemaining() { return remaining; }
    public int getScore() { return score; }
}
