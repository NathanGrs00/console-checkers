package state;

import facade.GameFacade;
import model.Color;
import model.Move;

import java.util.List;

public class MultiJumpState implements GameState {
    private GameFacade facade;
    private List<Move> moves;
    private Color color;

    public MultiJumpState(GameFacade facade, List<Move> multiJumpMoves, Color currentPlayer) {
        this.facade = facade;
        this.moves = multiJumpMoves;
        this.color = currentPlayer;
    }

    @Override
    public void makeMove(Move move) {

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
