import facade.GameFacade;
import facade.PlayerMenuService;
import model.Color;
import player.Player;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        // One Scanner for the whole console, shared by the menu and the human players.
        Scanner scanner = new Scanner(System.in);
        PlayerMenuService menu = new PlayerMenuService(scanner);
        Player whitePlayer = menu.askPlayerType(Color.WHITE).createFactory(scanner).createPlayer(Color.WHITE);
        Player blackPlayer = menu.askPlayerType(Color.BLACK).createFactory(scanner).createPlayer(Color.BLACK);

        GameFacade facade = new GameFacade(whitePlayer, blackPlayer);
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
