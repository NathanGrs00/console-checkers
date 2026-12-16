import java.util.ArrayList;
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

    public List<Move> legalMoves(Color color) {
        List<Move> legalMoves = new ArrayList<>();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece == null) {
                    continue;
                }
                if (piece.getColor() != color) {
                    continue;
                }
                legalMoves.addAll(getLegalMovesForPiece(row, col, piece));
            }
        }
        return legalMoves;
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

    private List<Move> getLegalMovesForPiece(int row, int col, Piece piece) {
        List<Move> legalMoves = new ArrayList<>();
        int rowStep = (piece.getColor() == Color.WHITE) ? -1 : 1;

        Position from = new Position(row, col);
        Position toLeft = new Position(row + rowStep, col - 1);
        Position toRight = new Position(row + rowStep, col + 1);
        Position backLeft = new Position(row - rowStep, col - 1);
        Position backRight = new Position(row - rowStep, col + 1);

        Move moveLeft = new Move(from, toLeft);
        Move moveRight = new Move(from, toRight);
        Move moveBackLeft = new Move(from, backLeft);
        Move moveBackRight = new Move(from, backRight);

        if (isEmptyOnBoard(toLeft)) {
            legalMoves.add(moveLeft);
        }
        if (isEmptyOnBoard(toRight)) {
            legalMoves.add(moveRight);
        }
        if (piece.canMoveBackward()) {
            if (isEmptyOnBoard(backLeft)) {
                legalMoves.add(moveBackLeft);
            }
            if (isEmptyOnBoard(backRight)) {
                legalMoves.add(moveBackRight);
            }
        }
        return legalMoves;
    }

    private boolean isEmptyOnBoard(Position position) {
        int row = position.getRow();
        int col = position.getCol();

        return row >= 0 && row < 8 && col >= 0 && col < 8 && board[row][col] == null;
    }
}
