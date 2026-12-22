package model;

public class Man implements Piece {
    private final Color color;

    public Man(Color color) {
        this.color = color;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public boolean canMoveBackward() {
        return false;
    }

    @Override
    public char getSymbol() {
        return (color == Color.WHITE) ? 'w' : 'b';
    }
}
