package state;

import model.Color;
import model.Move;

public interface GameState {
    void makeMove(Move move);
    boolean checkGameEnd();
    Color getWinner();
}
