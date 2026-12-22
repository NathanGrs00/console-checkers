package player;

import model.Board;
import model.Color;
import model.Move;
import strategy.MoveStrategy;

import java.util.List;

public class Player {
    private final Color color;
    private final MoveStrategy strategy;

    public Player(Color color, MoveStrategy strategy) {
        this.color = color;
        this.strategy = strategy;
    }

    public Color getColor() {
        return color;
    }

    public Move chooseMove(Board board, List<Move> allowedMoves) {
        return strategy.chooseMove(board, allowedMoves, color);
    }
}
