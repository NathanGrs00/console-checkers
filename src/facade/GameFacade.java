package facade;

import model.Board;
import model.Color;
import model.Move;
import player.Player;
import state.GameState;
import state.WhiteTurnState;

import java.util.List;

public class GameFacade {
    private final InputParseService parser = new InputParseService();
    private final BoardPrintService printer = new BoardPrintService();
    private final Board board;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private GameState gameState = new WhiteTurnState(this);

    public GameFacade(Board board, Player whitePlayer, Player blackPlayer) {
        this.board = board;
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
    }

    public void makeMove(String userText) {
        Move move = parser.parseMove(userText);
        gameState.makeMove(move);
    }

    public void showBoard() {
        printer.printBoard(board);
    }

    public boolean checkGameEnd() {
        return gameState.checkGameEnd();
    }

    public Color getWinner() {
        return gameState.getWinner();
    }

    public List<Move> getLegalMoves() {
        return gameState.legalMoves();
    }

    public Player getPlayer(Color color) {
        return (color == Color.WHITE) ? whitePlayer : blackPlayer;
    }

    public void changeState(GameState state) {
        this.gameState = state;
    }

    public Board getBoard() {
        return board;
    }
}