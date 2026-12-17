package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;
import java.util.List;

public class MultiJumpState implements GameState {
    private GameFacade facade;
    private List<Move> allowedCaptures;
    private Color color;
    private GameState nextState;

    public MultiJumpState(GameFacade facade, GameState nextState, List<Move> multiJumpMoves, Color currentPlayer) {
        this.facade = facade;
        this.nextState = nextState;
        this.allowedCaptures = multiJumpMoves;
        this.color = currentPlayer;
    }

    @Override
    public void makeMove(Move move) {
        Board board = facade.getBoard();
        if (!allowedCaptures.contains(move)) {
            throw new IllegalArgumentException("You must continue capturing with the same piece.");
        }

        board.movePiece(move);
        List<Move> newCaptures = board.capturesFromPosition(move.getTo());
        if (!newCaptures.isEmpty()) {
            this.facade.changeState(new MultiJumpState(facade, nextState, newCaptures, color));
            return;
        }

        Color opponent = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;
        List<Move> opponentMoves = board.legalMoves(opponent);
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
