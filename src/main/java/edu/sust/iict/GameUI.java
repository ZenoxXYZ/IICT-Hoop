package edu.sust.iict;

import java.util.function.IntConsumer;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

// Creates controls once and switches their visibility between rounds.
public final class GameUI extends Group {
    private final Label score = label(330, 130);
    private final Label time = label(535, 130);
    private final Label hint = label(20, 494);
    private final ProgressBar power = new ProgressBar(0);
    private final RoundPanel menu;
    private final RoundPanel results;
    private GameSession.State shown;

    public GameUI(IntConsumer start, Runnable restart, Runnable mainMenu, Runnable exit) {
        menu = new MenuPanel(start, exit);
        results = new ResultsPanel(restart, mainMenu, exit);
        power.setLayoutX(390);
        power.setLayoutY(515);
        power.setPrefWidth(180);
        power.setStyle("-fx-accent: #ff842e;");
        hint.setText("Hold SPACE · release to shoot\nAim for 65% power");
        hint.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-background-color: #101f38; -fx-padding: 5;");
        getChildren().addAll(score, time, hint, power, menu, results);
    }

    private Label label(double x, double y) {
        Label label = new Label();
        label.setLayoutX(x);
        label.setLayoutY(y);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        return label;
    }

    public void refresh(GameSession session, Shot shot) {
        boolean playing = session.getState() == GameSession.State.PLAYING;
        score.setText("SCORE " + session.getScore());
        time.setText("TIME " + (int) Math.ceil(session.getRemaining()));
        power.setProgress(shot.getPower());
        score.setVisible(playing);
        time.setVisible(playing);
        power.setVisible(playing);
        hint.setVisible(playing);
        menu.setVisible(session.getState() == GameSession.State.MENU);
        results.setVisible(session.getState() == GameSession.State.RESULTS);
        if (shown != session.getState()) {
            shown = session.getState();
            RoundPanel active = shown == GameSession.State.MENU ? menu : results;
            if (!playing) active.refresh(session);
        }
    }
}
