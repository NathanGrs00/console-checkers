package state;

import facade.GameFacade;
import model.Color;

public class BlackTurnState extends NormalTurnState {

    public BlackTurnState(GameFacade facade) {
        super(facade, Color.BLACK);
    }

    @Override
    GameState nextState() {
        return new WhiteTurnState(facade);
    }
}
