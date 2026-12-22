package strategy;

import facade.InputParseService;
import model.Board;
import model.Color;
import model.Move;

import java.util.List;
import java.util.Scanner;

public class HumanMoveStrategy implements MoveStrategy {
    private final InputParseService parser = new InputParseService();
    private final Scanner scanner;

    public HumanMoveStrategy(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Move chooseMove(Board board, List<Move> allowedMoves, Color color) {
        // Only the format is checked here: the game state checks if the move is legal,
        // so the player still gets messages like "You must make a capture!".
        while (true) {
            System.out.println(color + ", make your move (e.g., a3-b4): ");
            String userInput = scanner.nextLine();
            try {
                return parser.parseMove(userInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
