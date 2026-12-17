package model;

public interface Piece {
    Color getColor();
    boolean canMoveBackward();
    char getSymbol();
}
