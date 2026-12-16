public class Position {
    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public boolean equals(Object obj) {
        // equals takes an Object not a Move here:
        // because Java's version takes an Object and .contains always calls an Object.
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return (row == position.row && col == position.col);
    }
}
