package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;

import java.util.List;

public class BlackTurnState implements GameState {
    private GameFacade facade;

    public BlackTurnState(GameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void makeMove(Move move) {
        Board board = this.facade.getBoard();
        List<Move> legalMoves = board.legalMoves(Color.BLACK);

        if (legalMoves.contains(move)) {
            board.movePiece(move);

            List<Move> opponentMoves = board.legalMoves(Color.WHITE);
            if (opponentMoves.isEmpty()) {
                this.facade.changeState(new GameOverState(Color.BLACK));
                return;
            }

            this.facade.changeState(new WhiteTurnState(this.facade));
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
