package edu.sust.iict;

import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineCap;

// Keeps fixed hoop geometry separate from the background and future ball.
public final class Hoop {
    private static final double RIM_X = 480; // mainly bascket er position and ball ta exactly jedike porbe finally
    private static final double RIM_Y = 240;
    private static final double RIM_WIDTH = 104;
    private static final double RIM_HEIGHT = 20;
    private static final double NET_HEIGHT = 64;
    private final Group backView = new Group();
    private final Group frontView = new Group();

    public Hoop() {
        backView.setTranslateX(RIM_X);
        backView.setTranslateY(RIM_Y);
        frontView.setTranslateX(RIM_X);
        frontView.setTranslateY(RIM_Y);
        createBackboard();
        backView.getChildren().addAll(rim(0, 9, "#731c18"), rim(0, 5, "#ff641d"));
        createNet();
        frontView.getChildren().addAll(rim(180, 9, "#9a201b"), rim(180, 5, "#ff4b18"));
    }

    public Group getBackView() {
        return backView;
    }

    public Group getFrontView() {
        return frontView;
    }

    public double getRimX() {
        return RIM_X;
    }

    public double getRimY() {
        return RIM_Y;
    }

    public double getRimWidth() {
        return RIM_WIDTH;
    }

    public double getRimHeight() {
        return RIM_HEIGHT;
    }

    private void createBackboard() {
        Rectangle board = new Rectangle(-70, -59, 140, 82);
        board.setArcWidth(6);
        board.setArcHeight(6);
        board.setFill(LinearGradient.valueOf("from 0% 0% to 0% 100%, #fff2ed, #d0d8ed"));
        board.setStroke(Color.web("#111b32"));
        board.setStrokeWidth(3);
        board.setEffect(new DropShadow(6, 2, 4, Color.color(0, 0, 0, 0.55)));
        Rectangle inset = new Rectangle(-62, -51, 124, 66);
        inset.setFill(LinearGradient.valueOf("from 0% 0% to 0% 100%, #172440, #233d63"));
        Rectangle target = new Rectangle(-27, -24, 54, 33);
        target.setFill(Color.TRANSPARENT);
        target.setStroke(Color.web("#f3e9e5"));
        target.setStrokeWidth(2);
        backView.getChildren().addAll(board, inset, target);
    }

    private void createNet() {
        Group mesh = new Group();
        // Clipping the crossing strands gives the net its tapered outline.
        mesh.setClip(new Polygon(-44, 4, 44, 4, 25, NET_HEIGHT, -25, NET_HEIGHT));
        for (int x = -108; x <= 108; x += 18) {
            mesh.getChildren().addAll(strand(x, 4, x + 60, NET_HEIGHT),
                    strand(x, 4, x - 60, NET_HEIGHT));
        }
        frontView.getChildren().addAll(mesh, strand(-44, 4, -25, NET_HEIGHT),
                strand(44, 4, 25, NET_HEIGHT), strand(-25, NET_HEIGHT, 25, NET_HEIGHT));
    }

    private Line strand(double x1, double y1, double x2, double y2) {
        Line line = new Line(x1, y1, x2, y2);
        line.setStroke(Color.web("#edf4ff"));
        line.setStrokeWidth(1.7);
        line.setStrokeLineCap(StrokeLineCap.ROUND);
        return line;
    }

    private Arc rim(double start, double width, String color) {
        Arc arc = new Arc(0, 0, RIM_WIDTH / 2, RIM_HEIGHT / 2, start, 180);
        arc.setType(ArcType.OPEN);
        arc.setFill(Color.TRANSPARENT);
        arc.setStroke(Color.web(color));
        arc.setStrokeWidth(width);
        arc.setStrokeLineCap(StrokeLineCap.ROUND);
        return arc;
    }
}
