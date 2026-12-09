package edu.sust.iict;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;

// A single reusable ball view; its center is the group's local origin.
public final class Basketball extends Group {
    public static final double RADIUS = 38; // ball er radius

    public Basketball() {
        Circle body = new Circle(RADIUS);
        body.setFill(RadialGradient.valueOf("focus-angle 225deg, focus-distance 35%, center 35% 25%, radius 80%, #ffb443, #e85b12 65%, #923217"));
        body.setStroke(Color.web("#552819"));
        body.setStrokeWidth(2);
        Ellipse seam = new Ellipse(14, RADIUS);
        seam.setFill(Color.TRANSPARENT);
        seam.setStroke(Color.web("#552819"));
        seam.setStrokeWidth(2);
        Line across = new Line(-RADIUS, 0, RADIUS, 0);
        across.setStroke(Color.web("#552819"));
        across.setStrokeWidth(2);
        getChildren().addAll(body, seam, across);
        place(480, 475, 1);
    }

    public void place(double x, double y, double scale) {
        setTranslateX(x);
        setTranslateY(y);
        setScaleX(scale); // scale mainly ball er size depend kore
        setScaleY(scale);
    }
}
