package factory;

import model.Color;
import model.Man;
import model.Piece;

public class ManFactory implements PieceFactory {
    @Override
    public Piece createPiece(Color color) {
        return new Man(color);
    }
}
