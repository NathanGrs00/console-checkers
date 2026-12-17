package model;

public enum Color {
    WHITE,
    BLACK;

    public Color getOpponent() {
        return (this == Color.WHITE) ? Color.BLACK : Color.WHITE;
    }
}


