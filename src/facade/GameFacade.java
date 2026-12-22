package facade;

import model.Board;
import model.Color;
import model.Move;

import java.util.List;

public class GameFacade {
    private final InputParseService parser = new InputParseService();
    private final BoardPrintService printer = new BoardPrintService();
    private final Board board = new Board();
    private Color currentPlayer = Color.WHITE;

    public void makeMove(String userText) {
        Move move = parser.parseMove(userText);
        List<Move> legalMoves = board.legalMoves(currentPlayer);
        if (legalMoves.contains(move)) {
            board.movePiece(move);
            currentPlayer = opponentColor();
        } else {
            throw new IllegalArgumentException("Illegal move");
        }
    }

    public void showBoard() {
        printer.printBoard(board);
    }

    public boolean checkGameEnd() {
        List<Move> legalMoves = board.legalMoves(currentPlayer);
        return legalMoves.isEmpty();
    }

    public Color getWinner() {
        return opponentColor();
    }

    private Color opponentColor() {
        return (currentPlayer == Color.WHITE) ? Color.BLACK : Color.WHITE;
    }
}