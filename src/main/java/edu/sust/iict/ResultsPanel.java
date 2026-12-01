package edu.sust.iict;

public final class ResultsPanel extends RoundPanel {
    public ResultsPanel(Runnable restart, Runnable menu, Runnable exit) {
        super("ROUND COMPLETE");
        button("Play again", restart);
        button("Main menu", menu);
        button("Exit", exit);
    }

    @Override
    public void refresh(GameSession session) {
        summary.setText("Score: " + session.getScore() + "  |  " + session.getDuration() + " seconds");
    }
}
