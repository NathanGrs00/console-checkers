package state;

import facade.GameFacade;
import model.Board;
import model.Color;
import model.Move;
import java.util.List;

abstract class NormalTurnState implements GameState {
    protected final GameFacade facade;
    private final Color color;

    abstract GameState nextState();

    protected NormalTurnState(GameFacade facade, Color color) {
        this.color = color;
        this.facade = facade;
    }

    @Override
    public List<Move> legalMoves() {
        return this.facade.getBoard().legalMoves(this.color);
    }

    @Override
    public void makeMove(Move move) {
        Board board = this.facade.getBoard();
        List<Move> legalMoves = legalMoves();

        if (legalMoves.contains(move)) {
            board.movePiece(move);

            if (move.isCapture()) {
                List<Move> multiJumpMoves = board.capturesFromPosition(move.getTo());
                if (!multiJumpMoves.isEmpty()) {
                    this.facade.changeState(new MultiJumpState(this.facade, nextState(), multiJumpMoves, color));
                    return;
                }
            }

            List<Move> opponentMoves = board.legalMoves(color.getOpponent());
            if (opponentMoves.isEmpty()) {
                this.facade.changeState(new GameOverState(color));
                return;
            }

            this.facade.changeState(nextState());

        } else {
            boolean onlyCaptures = !legalMoves.isEmpty();
            for (Move legalMove : legalMoves) {
                if (!legalMove.isCapture()) {
                    onlyCaptures = false;
                    break;
                }
            }
            if (onlyCaptures && !move.isCapture()) {
                throw new IllegalArgumentException("You must make a capture!");
            }
            throw new IllegalArgumentException("Illegal move.");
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
