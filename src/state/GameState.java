package state;

import model.Color;
import model.Move;

import java.util.List;

public interface GameState {
    List<Move> legalMoves();
    void makeMove(Move move);
    boolean checkGameEnd();
    Color getWinner();
}
