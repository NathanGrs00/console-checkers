package builder;

import facade.GameFacade;
import model.Board;

public class GameBuilder {
    private boolean forceCaptureEnabled = true;

    public GameBuilder forcedCapture(boolean enable) {
        this.forceCaptureEnabled = enable;
        return this;
    }

    public GameFacade build() {
        Board board = new Board(forceCaptureEnabled);
        GameFacade facade = new GameFacade(board);
        return facade;
    }
}
