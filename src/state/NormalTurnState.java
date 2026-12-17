package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;
import java.util.List;

abstract class NormalTurnState implements GameState {
    protected GameFacade facade;
    private Color color;

    abstract GameState nextState();

    public NormalTurnState(GameFacade facade, Color color) {
        this.color = color;
        this.facade = facade;
    }

    @Override
    public void makeMove(Move move) {
        Board board = this.facade.getBoard();
        List<Move> legalMoves = board.legalMoves(this.color);

        if (legalMoves.contains(move)) {
            board.movePiece(move);

            if (Math.abs(move.getFrom().getRow() - move.getTo().getRow()) == 2) {
                List<Move> multiJumpMoves = board.capturesFromPosition(move.getTo());
                if (!multiJumpMoves.isEmpty()) {
                    this.facade.changeState(new MultiJumpState(this.facade, nextState(), multiJumpMoves, color));
                    return;
                }
            }

            Color opponent = (this.color == Color.WHITE) ? Color.BLACK : Color.WHITE;
            List<Move> opponentMoves = board.legalMoves(opponent);
            if (opponentMoves.isEmpty()) {
                this.facade.changeState(new GameOverState(color));
                return;
            }

            this.facade.changeState(nextState());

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
