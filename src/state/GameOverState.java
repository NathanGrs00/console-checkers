package state;

import model.Color;
import model.Move;

public class GameOverState implements GameState {
    private final Color winner;

    public GameOverState(Color winner) {
        this.winner = winner;
    }

    @Override
    public void makeMove(Move move) {
        throw new IllegalStateException("Sorry. The game is over. No more moves can be made.");
    }

    @Override
    public boolean checkGameEnd() {
        return true;
    }

    @Override
    public Color getWinner() {
        return winner;
    }
}
