package edu.sust.iict;

// A scoring policy receives the ball center at the backboard plane.
public interface BasketRule {
    int points(double x, double y, double radius);
}
