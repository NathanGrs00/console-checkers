package facade;

import factory.PlayerType;
import model.Color;

import java.util.Scanner;

public class PlayerMenuService {
    private final Scanner scanner;

    public PlayerMenuService(Scanner scanner) {
        this.scanner = scanner;
    }

    public PlayerType askPlayerType(Color color) {
        while (true) {
            System.out.println("Who plays " + color.name().toLowerCase() + "? 1) Human  2) Computer");
            String userInput = scanner.nextLine().trim();
            switch (userInput) {
                case "1":
                    return PlayerType.HUMAN;
                case "2":
                    return PlayerType.COMPUTER;
                default:
                    System.out.println("Invalid choice, please enter 1 or 2.");
            }
        }
    }
}
