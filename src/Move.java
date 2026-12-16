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
        // equals takes an Object not a Move here:
        // because Java's version takes an Object and .contains always calls an Object.
        if (!(obj instanceof Move)) {
            return false;
        }
        Move move = (Move) obj;
        return (from.equals(move.from) && to.equals(move.to));
    }
}
