package model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    public static final int SIZE = 8;
    private final Piece[][] board = new Piece[SIZE][SIZE];
    private final boolean forceCaptureEnabled;

    public Board(boolean forceCaptureEnabled) {
        this.forceCaptureEnabled = forceCaptureEnabled;
    }

    public Piece getPiece(Position position) {
        int row = position.getRow();
        int col = position.getCol();
        return board[row][col];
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
        if (move.isCapture()) {
            removePiece(getHalfwayPosition(move));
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
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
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
        if (forceCaptureEnabled) {
            if (!captures.isEmpty()) return captures;
        }
        List<Move> allMoves = new ArrayList<>(legalMoves);
        allMoves.addAll(captures);
        return allMoves;
    }

    public List<Move> capturesFromPosition(Position position) {
        Piece piece = getPiece(position);
        if (piece == null) {
            throw new IllegalArgumentException("No piece at the given position.");
        }
        return findCaptures(position.getRow(), position.getCol(), piece);
    }

    public Board copy() {
        Board newBoard = new Board(forceCaptureEnabled);
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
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

        List<Move> candidates = new ArrayList<>();
        Move moveLeft = new Move(from, toLeft);
        Move moveRight = new Move(from, toRight);
        Move moveBackLeft = new Move(from, backLeft);
        Move moveBackRight = new Move(from, backRight);

        candidates.add(moveLeft);
        candidates.add(moveRight);
        if (piece.canMoveBackward()) {
            candidates.add(moveBackLeft);
            candidates.add(moveBackRight);
        }

        for (Move move : candidates) {
            if (isEmptyOnBoard(move.getTo())) {
                legalMoves.add(move);
            }
        }
        return legalMoves;
    }

    private List<Move> findCaptures(int row, int col, Piece piece) {
        List<Move> captures = new ArrayList<>();
        int rowStep = (piece.getColor() == Color.WHITE) ? -1 : 1;

        Position from = new Position(row, col);
        Position farLeft = new Position(row + 2 * rowStep, col - 2);
        Position farRight = new Position(row + 2 * rowStep, col + 2);
        Position backFarLeft = new Position(row - 2 * rowStep, col - 2);
        Position backFarRight = new Position(row - 2 * rowStep, col + 2);

        List<Move> candidates = new ArrayList<>();
        candidates.add(new Move(from, farLeft));
        candidates.add(new Move(from, farRight));
        if (piece.canMoveBackward()) {
            candidates.add(new Move(from, backFarLeft));
            candidates.add(new Move(from, backFarRight));
        }

        for (Move candidate : candidates) {
            if (isEmptyOnBoard(candidate.getTo())) {
                Position halfway = getHalfwayPosition(candidate);
                if (hasOpponent(halfway, piece.getColor())) {
                    captures.add(candidate);
                }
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

        return row >= 0 && row < SIZE && col >= 0 && col < SIZE && board[row][col] == null;
    }

    private Position getHalfwayPosition(Move move) {
        Position from = move.getFrom();
        Position to = move.getTo();
        int capturedRow = (from.getRow() + to.getRow()) / 2;
        int capturedCol = (from.getCol() + to.getCol()) / 2;
        return new Position(capturedRow, capturedCol);
    }
}
