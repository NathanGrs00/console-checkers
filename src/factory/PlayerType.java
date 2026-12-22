package factory;

import java.util.Scanner;

public enum PlayerType {
    HUMAN,
    COMPUTER;

    public PlayerFactory createFactory(Scanner scanner) {
        return switch (this) {
            case HUMAN -> new HumanPlayerFactory(scanner);
            case COMPUTER -> new ComputerPlayerFactory();
        };
    }
}
