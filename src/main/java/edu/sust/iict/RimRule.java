package edu.sust.iict;

public final class RimRule implements BasketRule {
    public static final int BASKET_POINTS = 10;
    private final double x;
    private final double y;
    private final double width;
    private final double height;

    public RimRule(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public int points(double ballX, double ballY, double radius) {
        return radius >= 0 && Math.abs(ballX - x) + radius <= width / 2
                && Math.abs(ballY - y) <= height / 2 ? BASKET_POINTS : 0;
    }
}
