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
        if (Math.abs(from.getRow() - to.getRow()) == 2) {
            int capturedRow = (from.getRow() + to.getRow()) / 2;
            int capturedCol = (from.getCol() + to.getCol()) / 2;
            Position capturedPosition = new Position(capturedRow, capturedCol);
            removePiece(capturedPosition);
        }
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
        List<Move> captures = new ArrayList<>();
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
                captures.addAll(findCaptures(row, col, piece));
            }
        }
        if (!captures.isEmpty()) return captures;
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

    private List<Move> findCaptures(int row, int col, Piece piece) {
        List<Move> captures = new ArrayList<>();
        int rowStep = (piece.getColor() == Color.WHITE) ? -1 : 1;

        Position from = new Position(row, col);
        Position left = new Position(row + rowStep, col - 1);
        Position right = new Position(row + rowStep, col + 1);
        Position backLeft = new Position(row - rowStep, col - 1);
        Position backRight = new Position(row - rowStep, col + 1);

        Position farLeft = new Position(row + 2 * rowStep, col - 2);
        Position farRight = new Position(row + 2 * rowStep, col + 2);
        Position backFarLeft = new Position(row - 2 * rowStep, col - 2);
        Position backFarRight = new Position(row - 2 * rowStep, col + 2);

        if (isEmptyOnBoard(farLeft) && hasOpponent(left, piece.getColor())) {
            captures.add(new Move(from, farLeft));
        }
        if (isEmptyOnBoard(farRight) && hasOpponent(right, piece.getColor())) {
            captures.add(new Move(from, farRight));
        }
        if (piece.canMoveBackward()) {
            if (isEmptyOnBoard(backFarLeft) && hasOpponent(backLeft, piece.getColor())) {
                captures.add(new Move(from, backFarLeft));
            }
            if (isEmptyOnBoard(backFarRight) && hasOpponent(backRight, piece.getColor())) {
                captures.add(new Move(from, backFarRight));
            }
        }

        return captures;
    }

    private boolean hasOpponent(Position position, Color color) {
        return getPiece(position) != null && getPiece(position).getColor() != color;
    }

    private boolean isEmptyOnBoard(Position position) {
        int row = position.getRow();
        int col = position.getCol();

        return row >= 0 && row < 8 && col >= 0 && col < 8 && board[row][col] == null;
    }
}
