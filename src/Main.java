import builder.GameBuilder;
import facade.GameFacade;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        GameBuilder builder = new GameBuilder();
        GameFacade facade = builder.build();
        facade.showBoard();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            if (facade.checkGameEnd()) {
                System.out.println("Game over! Winner: " + facade.getWinner());
                break;
            }

            System.out.println("Make your move (e.g., a3-b4): ");
            String userInput = scanner.nextLine();
            try {
                facade.makeMove(userInput);
                facade.showBoard();
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
