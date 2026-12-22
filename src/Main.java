import builder.GameBuilder;
import facade.GameFacade;
import facade.PlayerMenuService;
import model.Color;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlayerMenuService menu = new PlayerMenuService(scanner);
        GameFacade facade = new GameBuilder()
                                .setPlayers(menu.askPlayerType(Color.WHITE), menu.askPlayerType(Color.BLACK))
                                .setScanner(scanner)
                                .build();
        facade.showBoard();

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
