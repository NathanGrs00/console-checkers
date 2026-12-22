package factory;

import model.Color;
import model.Piece;

public interface PieceFactory {
    Piece createPiece(Color color);
}
