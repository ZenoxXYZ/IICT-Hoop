package edu.sust.iict;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

// Configures the M01 window and displays an initialization message.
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

    // FXGL calls this after preparing the game scene.
    @Override
    protected void initUI() {
        Text initializationMessage = new Text("IICT Hoop initialized successfully");
        initializationMessage.setFont(Font.font(24));
        FXGL.addUINode(initializationMessage, 40, 60);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
