import java.util.List;

public class Board {
    private Piece[][] board = new Piece[8][8];

    public Piece getPiece(Position position) {
        int row = position.getRow();
        int col = position.getCol();
        Piece piece = board[row][col];
        return piece;
    }

    public void placePiece(Position position, Piece piece) {
        int row = position.getRow();
        int col = position.getCol();
        board[row][col] = piece;
    }

    public void movePiece(Move move) {
        Position from = move.getFrom();
        Position to = move.getTo();
        Piece piece = getPiece(from);
        removePiece(from);
        placePiece(to, piece);
    }

    public void removePiece(Position position) {
        int row = position.getRow();
        int col = position.getCol();
        board[row][col] = null;
    }

    public List<Move> getLegalMoves(Color color) {
        return null;
    }

    public Board copy() {
        Board newBoard = new Board();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                Position position = new Position(row, col);
                newBoard.placePiece(position, piece);
            }
        }
        return newBoard;
    }
}
