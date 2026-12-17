package state;

import facade.GameFacade;
import model.Color;

public class WhiteTurnState extends NormalTurnState {

    public WhiteTurnState(GameFacade facade) {
        super(facade, Color.WHITE);
    }

    @Override
    GameState nextState() {
        return new BlackTurnState(facade);
    }
}
