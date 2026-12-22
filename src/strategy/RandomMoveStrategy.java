package strategy;

import model.Board;
import model.Color;
import model.Move;

import java.util.List;
import java.util.Random;

public class RandomMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public Move chooseMove(Board board, List<Move> allowedMoves, Color color) {
        if (allowedMoves.isEmpty()) {
            throw new IllegalArgumentException("There are no moves to choose from.");
        }
        return allowedMoves.get(random.nextInt(allowedMoves.size()));
    }
}
