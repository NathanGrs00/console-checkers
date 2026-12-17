package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;

import java.util.List;

public class WhiteTurnState implements GameState {
    private GameFacade facade;

    public WhiteTurnState(GameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void makeMove(Move move) {
        Board board = this.facade.getBoard();
        List<Move> legalMoves = board.legalMoves(Color.WHITE);

        if (legalMoves.contains(move)) {
            board.movePiece(move);

            if (Math.abs(move.getFrom().getRow() - move.getTo().getRow()) == 2) {
                List<Move> multiJumpMoves = board.capturesFromPosition(move.getTo());
                if (!multiJumpMoves.isEmpty()) {
                    this.facade.changeState(new MultiJumpState(this.facade, multiJumpMoves, Color.WHITE));
                    return;
                }
            }

            List<Move> opponentMoves = board.legalMoves(Color.BLACK);
            if (opponentMoves.isEmpty()) {
                this.facade.changeState(new GameOverState(Color.WHITE));
                return;
            }

            this.facade.changeState(new BlackTurnState(this.facade));
        } else {
            throw new IllegalArgumentException("Illegal move");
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
