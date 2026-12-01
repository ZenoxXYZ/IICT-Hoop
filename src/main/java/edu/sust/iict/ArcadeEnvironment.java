package edu.sust.iict;

import com.almasb.fxgl.app.scene.GameView;
import com.almasb.fxgl.dsl.FXGL;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeLineCap;

// Combines the static artwork, hoop and foreground guard in drawing order.
public final class ArcadeEnvironment {
    private final Hoop hoop = new Hoop();

    public void addToScene() {
        var scene = FXGL.getGameScene();
        scene.addGameView(new GameView(FXGL.texture("iict-arcade-environment.png"), 0));
        scene.addGameView(new GameView(hoop.getBackView(), 10));
        // A future ball can use depth 20, between the rear rim and the net.
        scene.addGameView(new GameView(hoop.getFrontView(), 30));
        scene.addGameView(new GameView(createGuard(), 40));
    }

    public Hoop getHoop() {
        return hoop;
    }

    private Group createGuard() {
        Group guard = new Group();
        Polygon frame = new Polygon(226, 368, 734, 368, 699, 424, 261, 424);
        frame.setFill(Color.color(0.02, 0.04, 0.09, 0.12));
        frame.setStroke(Color.web("#111c33"));
        frame.setStrokeWidth(9);
        guard.getChildren().add(frame);
        for (int i = 0; i <= 12; i++) {
            Line bar = new Line(238 + i * 40, 373, 267 + i * 35, 419);
            bar.setStroke(Color.web("#172439"));
            bar.setStrokeWidth(2);
            guard.getChildren().add(bar);
        }
        Line crossbar = new Line(244, 396, 716, 396);
        crossbar.setStroke(Color.web("#172439"));
        crossbar.setStrokeWidth(2);
        Line highlight = new Line(229, 364, 731, 364);
        highlight.setStroke(Color.web("#66778e"));
        highlight.setStrokeWidth(2);
        highlight.setStrokeLineCap(StrokeLineCap.ROUND);
        guard.getChildren().addAll(crossbar, highlight);
        return guard;
    }
}
