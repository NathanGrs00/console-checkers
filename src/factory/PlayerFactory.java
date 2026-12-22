package factory;

import model.Color;
import player.Player;

public interface PlayerFactory {
    Player createPlayer(Color color);
}
