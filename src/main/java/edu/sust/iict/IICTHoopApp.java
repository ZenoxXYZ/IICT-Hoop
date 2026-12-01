package edu.sust.iict;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.app.scene.GameView;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.input.UserAction;
import javafx.scene.input.KeyCode;
import javafx.application.Platform;

// Connects input, models and views through the FXGL lifecycle.
public class IICTHoopApp extends GameApplication {
    private final Shot shot = new Shot();
    private Basketball ball;
    private GameView ballView;
    private BasketRule rule;
    private final GameSession session = new GameSession();
    private GameUI ui;

    @Override
    protected void initInput() {
        FXGL.getInput().addAction(new UserAction("Shoot") {
            @Override
            protected void onActionBegin() {
                if (session.getState() == GameSession.State.PLAYING) shot.press();
            }
            @Override
            protected void onActionEnd() {
                if (session.getState() == GameSession.State.PLAYING) shot.release();
            }
        }, KeyCode.SPACE);
        FXGL.onKeyDown(KeyCode.ESCAPE, this::mainMenu);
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
        Hoop hoop = environment.getHoop();
        rule = new RimRule(hoop.getRimX(), hoop.getRimY(), hoop.getRimWidth(), hoop.getRimHeight());
        ball = new Basketball();
        ballView = new GameView(ball, 35);
        FXGL.getGameScene().addGameView(ballView);
    }

    @Override
    protected void initUI() {
        ui = new GameUI(this::startRound, () -> startRound(session.getDuration()), this::mainMenu, Platform::exit);
        FXGL.addUINode(ui);
        ui.refresh(session, shot);
    }

    private void startRound(int seconds) {
        shot.reset();
        session.start(seconds);
    }

    private void mainMenu() {
        shot.reset();
        session.menu();
    }

    @Override
    protected void onUpdate(double seconds) {
        session.update(seconds);
        if (session.getState() != GameSession.State.PLAYING) shot.reset();
        else if (shot.update(seconds)) {
            int points = rule.points(shot.getX(), shot.getLandingY(), Basketball.RADIUS * 0.46);
            session.addPoints(points);
            if (ui != null) ui.shotResult(points);
        }
        if (ball != null) ball.place(shot.getX(), shot.getY(), shot.getScale());
        // Approach in front of the net, then descend between the rim halves.
        if (ballView != null) ballView.setZ(shot.isDescending() ? 20 : 35);
        if (ball != null) ball.setVisible(session.getState() == GameSession.State.PLAYING);
        if (ui != null) ui.refresh(session, shot);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
