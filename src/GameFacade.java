import java.util.List;

class GameFacade {
    private Color currentPlayer = Color.WHITE;
    private Board board = new Board();

    public void makeMove(String userText) {
        userText = userText.toLowerCase();
        Move move = parseMove(userText);
        List<Move> legalMoves = board.legalMoves(currentPlayer);
        if (legalMoves.contains(move)) {
            board.movePiece(move);
            currentPlayer = opponentColor();
        } else {
            throw new IllegalArgumentException("Illegal move");
        }
    }

    public void showBoard() {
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

    public boolean checkGameEnd() {
        List<Move> legalMoves = board.legalMoves(currentPlayer);
        return legalMoves.isEmpty();
    }

    public Color getWinner() {
        return opponentColor();
    }

    private Move parseMove(String userText) {
        String[] parts = userText.split("-");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid move format, please use the format 'from-to', e.g., 'a3-b4'");
        }
        Position from = parsePosition(parts[0]);
        Position to = parsePosition(parts[1]);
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
        int row = 8 - Character.getNumericValue(rowChar);
        if (col < 0 || col > 7 || row < 0 || row > 7) {
            throw new IllegalArgumentException("Not in the grid. Columns are a-h and rows are 1-8.");
        }
        return new Position(row, col);
    }

    private Color opponentColor() {
        return (currentPlayer == Color.WHITE) ? Color.BLACK : Color.WHITE;
    }
}