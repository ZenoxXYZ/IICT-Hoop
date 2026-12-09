package edu.sust.iict;

import java.util.function.IntConsumer;
import javafx.scene.control.ChoiceBox;

public final class MenuPanel extends RoundPanel {
    public MenuPanel(IntConsumer start, Runnable exit) {
        super("IICT HOOP");
        ChoiceBox<Integer> duration = new ChoiceBox<>();
        duration.getItems().addAll(30, 60, 90, 120); //round er somoy jei jei options visible thakbe
        duration.setValue(60); // initially duration jototuk dekhabe
        duration.setFocusTraversable(false);
        getChildren().add(duration);
        button("Start round", () -> start.accept(duration.getValue()));
        button("Exit", exit);
    }

    @Override
    public void refresh(GameSession session) {
        summary.setText("Choose round duration (seconds)");
    }
}
