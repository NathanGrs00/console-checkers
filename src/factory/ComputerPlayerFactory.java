package factory;

import model.Color;
import player.Player;
import strategy.RandomMoveStrategy;

public class ComputerPlayerFactory implements PlayerFactory {
    @Override
    public Player createPlayer(Color color) {
        return new Player(color, new RandomMoveStrategy());
    }
}
