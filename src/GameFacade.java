import java.util.List;

class GameFacade {
    private Color currentPlayer = Color.WHITE;
    private Board board = new Board();

    public void makeMove(Move move) {
        List<Move> legalMoves = board.legalMoves(currentPlayer);
        if (legalMoves.contains(move)) {
            board.movePiece(move);
            currentPlayer = (currentPlayer == Color.WHITE) ? Color.BLACK : Color.WHITE;
        } else {
            throw new IllegalArgumentException("Illegal move");
        }
    }

    public void showBoard() {

    }

    public void checkGameEnd() {

    }

    public void getWinner() {

    }
}