package factory;

import model.Color;
import player.Player;
import strategy.HumanMoveStrategy;

import java.util.Scanner;

public class HumanPlayerFactory implements PlayerFactory {
    // Shared with the rest of the console, so two Scanners don't compete for System.in.
    private final Scanner scanner;

    public HumanPlayerFactory(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Player createPlayer(Color color) {
        return new Player(color, new HumanMoveStrategy(scanner));
    }
}
