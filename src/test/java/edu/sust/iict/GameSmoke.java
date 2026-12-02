package edu.sust.iict;

import com.almasb.fxgl.dsl.FXGL;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

// Optional desktop integration runner, excluded from headless Surefire discovery.
public class GameSmoke extends IICTHoopApp {
    private static boolean passed;

    public static void main(String[] args) {
        launch(GameSmoke.class, args);
        if (!passed) throw new AssertionError("Desktop integration failed");
    }

    @Override
    protected void initUI() {
        super.initUI();
        FXGL.runOnce(() -> {
            try {
                exercise();
                passed = true;
                System.out.println("DESKTOP INTEGRATION PASS");
            } catch (Exception | AssertionError failure) {
                failure.printStackTrace();
            } finally {
                Platform.exit();
            }
        }, Duration.seconds(1));
    }

    private Object field(String name) throws Exception {
        var field = IICTHoopApp.class.getDeclaredField(name);
        field.setAccessible(true);
        return field.get(this);
    }

    private Node find(Parent parent, String text) {
        for (Node node : parent.getChildrenUnmodifiable()) {
            if (node instanceof Button button && button.getText().equals(text)) return button;
            if (node instanceof ChoiceBox<?> && text.equals("duration")) return node;
            if (node instanceof Parent child) {
                Node found = find(child, text);
                if (found != null) return found;
            }
        }
        return null;
    }

    private void click(Parent root, String text) { ((Button) find(root, text)).fire(); }
    private void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private int nodes(Parent root) {
        int total = root.getChildrenUnmodifiable().size();
        for (Node node : root.getChildrenUnmodifiable())
            if (node instanceof Parent child) total += nodes(child);
        return total;
    }

    private void capture(Parent ui, String name) throws Exception {
        WritableImage image = ui.getScene().snapshot(null);
        BufferedImage png = new BufferedImage((int) image.getWidth(), (int) image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < png.getHeight(); y++)
            for (int x = 0; x < png.getWidth(); x++) png.setRGB(x, y, image.getPixelReader().getArgb(x, y));
        ImageIO.write(png, "png", new File("target/" + name + ".png"));
        check(image.getWidth() == 960 && image.getHeight() == 540, "960x540 scene");
    }

    @SuppressWarnings("unchecked")
    private void exercise() throws Exception {
        GameUI ui = (GameUI) field("ui");
        GameSession session = (GameSession) field("session");
        Shot shot = (Shot) field("shot");
        Basketball ball = (Basketball) field("ball");
        com.almasb.fxgl.app.scene.GameView ballView =
                (com.almasb.fxgl.app.scene.GameView) field("ballView");
        capture(ui, "smoke-menu");
        for (int duration : new int[]{30, 60, 90, 120}) {
            ((ChoiceBox<Integer>) find(ui, "duration")).setValue(duration);
            click(ui, "Start round");
            check(session.getDuration() == duration, "duration selection");
            FXGL.getInput().mockKeyPress(KeyCode.SPACE);
            onUpdate(0.91);
            check(Math.abs(shot.getPower() - 0.65) < 0.0001, "charging");
            FXGL.getInput().mockKeyRelease(KeyCode.SPACE);
            check(shot.isFlying(), "release shoots");
            onUpdate(0.7);
            check(ballView.getZ() == 35 && ball.getTranslateY() < 240, "ascent in front, above rim");
            capture(ui, "smoke-ascent");
            onUpdate(0.7);
            check(ballView.getZ() == 20, "descent between rim halves");
            check(Math.abs(ball.localToScene(0, 0).getX() - 480) < 0.01
                    && Math.abs(ball.localToScene(0, 0).getY() - 240) < 0.01, "rendered center equals logical rim");
            check(session.getScore() == 10, "basket scores");
            capture(ui, "smoke-basket");
            onUpdate(0.01);
            check(session.getScore() == 10, "no duplicate score");
            onUpdate(1);
            check(!shot.isFlying(), "ball reset");
            FXGL.getInput().mockKeyPress(KeyCode.SPACE);
            onUpdate(2);
            FXGL.getInput().mockKeyRelease(KeyCode.SPACE);
            onUpdate(1.4);
            check(session.getScore() == 10, "overpowered miss");
            onUpdate(duration);
            check(session.getState() == GameSession.State.RESULTS && !shot.isFlying(), "expiry cancels flight");
            capture(ui, "smoke-results");
            FXGL.getInput().mockKeyPress(KeyCode.SPACE);
            FXGL.getInput().mockKeyRelease(KeyCode.SPACE);
            check(!shot.isFlying(), "no shooting after expiry");
            click(ui, "Play again");
            check(session.getScore() == 0 && session.getRemaining() == duration, "restart reset");
            onUpdate(duration);
            click(ui, "Main menu");
            check(session.getState() == GameSession.State.MENU, "menu navigation");
        }
        int count = nodes(ui);
        for (int i = 0; i < 20; i++) {
            click(ui, "Start round");
            onUpdate(120);
            click(ui, "Main menu");
        }
        check(nodes(ui) == count, "no duplicate UI nodes");
    }
}
