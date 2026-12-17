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

    public MultiJumpState(GameFacade facade, List<Move> multiJumpMoves, Color currentPlayer) {
        this.facade = facade;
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
            this.facade.changeState(new MultiJumpState(facade, newCaptures, color));
            return;
        }

        Color opponent = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;
        List<Move> opponentMoves = board.legalMoves(opponent);
        if (opponentMoves.isEmpty()) {
            this.facade.changeState(new GameOverState(color));
            return;
        }
        if (color == Color.WHITE) {
            this.facade.changeState(new BlackTurnState(facade));
        } else {
            this.facade.changeState(new WhiteTurnState(facade));
        }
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
