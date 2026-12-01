package edu.sust.iict;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

// Shared layout for the two modal screens; each supplies its own summary.
public abstract class RoundPanel extends VBox {
    protected final Label summary = new Label();

    protected RoundPanel(String title) {
        super(12);
        setAlignment(Pos.CENTER);
        setPrefSize(360, 310);
        setLayoutX(300);
        setLayoutY(175);
        setStyle("-fx-background-color: rgba(8,20,43,0.97); -fx-background-radius: 14; -fx-border-color: #36cfff; -fx-border-radius: 14; -fx-padding: 20;");
        Label heading = new Label(title);
        heading.setStyle("-fx-text-fill: #ff8335; -fx-font-size: 28px; -fx-font-weight: bold;");
        summary.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
        getChildren().addAll(heading, summary);
    }

    protected void button(String text, Runnable action) {
        Button button = new Button(text);
        button.setPrefWidth(240);
        button.setFocusTraversable(false);
        button.setOnAction(event -> action.run());
        getChildren().add(button);
    }

    public abstract void refresh(GameSession session);
}
