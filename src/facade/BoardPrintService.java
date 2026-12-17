package facade;

import model.Board;
import model.Piece;
import model.Position;

public class BoardPrintService {
    public void printBoard(Board board) {
        System.out.println("  +-----------------+");
        for (int row = 0; row < 8; row++) {
            System.out.print(8 - row + " | ");
            for (int col = 0; col < 8; col++) {
                Position position = new Position(row, col);
                Piece piece = board.getPiece(position);
                if (piece != null) {
                    System.out.print(piece.getSymbol() + " ");
                } else if ((row + col) % 2 == 1) {
                    System.out.print(". ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println("| ");
        }
        System.out.println("  +-----------------+");
        System.out.println("    a b c d e f g h");
    }
}
