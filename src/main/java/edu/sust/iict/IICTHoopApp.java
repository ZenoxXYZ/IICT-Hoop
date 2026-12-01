package edu.sust.iict;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.app.scene.GameView;
import com.almasb.fxgl.dsl.FXGL;

// Configures the window and installs the static M02 environment.
public class IICTHoopApp extends GameApplication {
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
        FXGL.getGameScene().addGameView(new GameView(new Basketball(), 20));
    }
    public static void main(String[] args) {
        launch(args);
    }
}
