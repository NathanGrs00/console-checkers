package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;
import java.util.List;

public class MultiJumpState implements GameState {
    private final GameFacade facade;
    private final List<Move> allowedCaptures;
    private final Color color;
    private final GameState nextState;

    public MultiJumpState(GameFacade facade, GameState nextState, List<Move> multiJumpMoves, Color currentPlayer) {
        this.facade = facade;
        this.nextState = nextState;
        this.allowedCaptures = List.copyOf(multiJumpMoves);
        this.color = currentPlayer;
    }

    @Override
    public List<Move> legalMoves() {
        return allowedCaptures;
    }

    @Override
    public void makeMove(Move move) {
        Board board = facade.getBoard();
        if (!legalMoves().contains(move)) {
            throw new IllegalArgumentException("You must continue capturing with the same piece.");
        }

        board.movePiece(move);
        List<Move> newCaptures = board.capturesFromPosition(move.getTo());
        if (!newCaptures.isEmpty()) {
            this.facade.changeState(new MultiJumpState(facade, nextState, newCaptures, color));
            return;
        }

        List<Move> opponentMoves = board.legalMoves(color.getOpponent());
        if (opponentMoves.isEmpty()) {
            this.facade.changeState(new GameOverState(color));
            return;
        }

        this.facade.changeState(nextState);
    }

    @Override
    public boolean checkGameEnd() {
        return false;
    }

    @Override
    public Color getWinner() {
        return null;
    }
}
