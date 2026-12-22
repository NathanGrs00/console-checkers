package state;

import model.Color;
import model.Move;

import java.util.List;

public class GameOverState implements GameState {
    private final Color winner;

    public GameOverState(Color winner) {
        this.winner = winner;
    }

    @Override
    public List<Move> legalMoves() {
        return List.of();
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
