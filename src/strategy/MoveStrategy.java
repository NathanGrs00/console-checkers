package strategy;

import model.Board;
import model.Color;
import model.Move;

import java.util.List;

public interface MoveStrategy {
    Move chooseMove(Board board, List<Move> allowedMoves, Color color);
}
