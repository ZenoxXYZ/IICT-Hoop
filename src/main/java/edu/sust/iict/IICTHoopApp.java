package edu.sust.iict;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.app.scene.GameView;
import com.almasb.fxgl.dsl.FXGL;
import javafx.scene.control.ProgressBar;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Label;

// Configures the window and installs the static M02 environment.
public class IICTHoopApp extends GameApplication {
    private final Shot shot = new Shot();
    private final ProgressBar power = new ProgressBar(0);
    private Basketball ball;
    private BasketRule rule;
    private final GameSession session = new GameSession();
    private final Label scoreLabel = new Label();

    @Override
    protected void initInput() {
        FXGL.onKeyDown(KeyCode.SPACE, () -> {
            if (session.getState() == GameSession.State.PLAYING) shot.press();
        });
        FXGL.onKeyUp(KeyCode.SPACE, () -> {
            if (session.getState() == GameSession.State.PLAYING) shot.release();
        });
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
        session.start(60);
        shot.aim(environment.getHoop().getRimX(), environment.getHoop().getRimY());
        Hoop hoop = environment.getHoop();
        rule = new RimRule(hoop.getRimX(), hoop.getRimY(), hoop.getRimWidth(), hoop.getRimHeight());
        ball = new Basketball();
        FXGL.getGameScene().addGameView(new GameView(ball, 20));
    }

    @Override
    protected void initUI() {
        power.setPrefWidth(180);
        FXGL.addUINode(power, 390, 515);
        scoreLabel.setStyle("-fx-text-fill: white; -fx-font-size: 22px;");
        FXGL.addUINode(scoreLabel, 330, 135);
    }

    @Override
    protected void onUpdate(double seconds) {
        session.update(seconds);
        if (session.getState() != GameSession.State.PLAYING) shot.reset();
        else if (shot.update(seconds)) session.addPoints(rule.points(shot.getX(), shot.getLandingY(), Basketball.RADIUS * 0.46));
        scoreLabel.setText("SCORE " + session.getScore() + "     TIME " + (int) Math.ceil(session.getRemaining()));
        if (ball != null) ball.place(shot.getX(), shot.getY(), shot.getScale());
        power.setProgress(shot.getPower());
    }
    public static void main(String[] args) {
        launch(args);
    }
}
