package model;

public class Move {
    private final Position from;
    private final Position to;

    public Move(Position from, Position to) {
        this.from = from;
        this.to = to;
    }

    public Position getFrom() {
        return from;
    }

    public Position getTo() {
        return to;
    }

    @Override
    public boolean equals(Object obj) {
        // equals takes an Object not a model.Move here:
        // because Java's version takes an Object and .contains always calls an Object.
        if (!(obj instanceof Move move)) {
            return false;
        }
        return (from.equals(move.from) && to.equals(move.to));
    }

    public boolean isCapture() {
        return Math.abs(from.getRow() - to.getRow()) == 2;
    }
}
