package edu.sust.iict;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.app.scene.GameView;
import com.almasb.fxgl.dsl.FXGL;
import javafx.scene.control.ProgressBar;
import javafx.scene.input.KeyCode;

// Configures the window and installs the static M02 environment.
public class IICTHoopApp extends GameApplication {
    private final Shot shot = new Shot();
    private final ProgressBar power = new ProgressBar(0);
    private Basketball ball;

    @Override
    protected void initInput() {
        FXGL.onKeyDown(KeyCode.SPACE, () -> shot.press());
        FXGL.onKeyUp(KeyCode.SPACE, () -> shot.release());
    }
    @Override
    protected void initSettings(GameSettings settings) {
        settings.setTitle("IICT Hoop");
        // An empty version hides FXGL's default version suffix in the title.
        settings.setVersion("");
        settings.setWidth(960);
        settings.setHeight(540);
        settings.setMainMenuEnabled(false);
        settings.setGameMenuEnabled(false);
        settings.setCloseConfirmation(false);
    }

    // FXGL calls this after preparing the game world.
    @Override
    protected void initGame() {
        ArcadeEnvironment environment = new ArcadeEnvironment();
        environment.addToScene();
        shot.aim(environment.getHoop().getRimX(), environment.getHoop().getRimY());
        ball = new Basketball();
        FXGL.getGameScene().addGameView(new GameView(ball, 20));
    }

    @Override
    protected void initUI() {
        power.setPrefWidth(180);
        FXGL.addUINode(power, 390, 515);
    }

    @Override
    protected void onUpdate(double seconds) {
        shot.update(seconds);
        if (ball != null) ball.place(shot.getX(), shot.getY(), shot.getScale());
        power.setProgress(shot.getPower());
    }
    public static void main(String[] args) {
        launch(args);
    }
}
