package facade;

import model.Move;
import model.Position;
import static model.Board.SIZE;

public class InputParseService {
    public Move parseMove(String userText) {
        userText = userText.toLowerCase();
        String[] parts = userText.split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid move format, please use the format 'from-to', e.g., 'a3-b4'");
        }
        Position from = parsePosition(parts[0].trim());
        Position to = parsePosition(parts[1].trim());
        return new Move(from, to);
    }

    private Position parsePosition(String userText) {
        if (userText.length() != 2) {
            throw new IllegalArgumentException("Invalid position format, please use the format 'a3', 'b4', etc.");
        }
        char colChar = userText.charAt(0);
        char rowChar = userText.charAt(1);
        // Subtracting the column letter by 'a' gets a value which is also our (0-7) column index.
        int col = colChar - 'a';
        int row = SIZE - Character.getNumericValue(rowChar);
        if (col < 0 || col > SIZE - 1 || row < 0 || row > SIZE - 1) {
            throw new IllegalArgumentException("Not in the grid. Columns are a-h and rows are 1-8.");
        }
        return new Position(row, col);
    }
}
