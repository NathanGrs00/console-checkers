package builder;

import factory.ManFactory;
import factory.PieceFactory;
import factory.PlayerType;
import facade.GameFacade;
import model.Board;
import model.Color;
import model.Position;
import player.Player;

import java.util.Scanner;

public class GameBuilder implements Builder {
    private static final int STARTING_ROWS = 3;
    private final PieceFactory pieceFactory = new ManFactory();
    private Scanner scanner;
    private boolean forceCaptureEnabled = true;
    private PlayerType whitePlayerChoice;
    private PlayerType blackPlayerChoice;

    @Override
    public GameFacade build() {
        if (scanner == null) {
            throw new IllegalStateException("Scanner must be set before building the game.");
        }
        if (whitePlayerChoice == null || blackPlayerChoice == null) {
            throw new IllegalStateException("Players must be set before building the game.");
        }
        Player whitePlayer = createPlayer(whitePlayerChoice, Color.WHITE);
        Player blackPlayer = createPlayer(blackPlayerChoice, Color.BLACK);
        Board board = new Board(forceCaptureEnabled);
        addPieces(board);
        GameFacade facade = new GameFacade(board, whitePlayer, blackPlayer);
        return facade;
    }

    @Override
    public Builder forcedCapture(boolean enable) {
        this.forceCaptureEnabled = enable;
        return this;
    }

    @Override
    public Builder setPlayers(PlayerType white, PlayerType black) {
        this.whitePlayerChoice = white;
        this.blackPlayerChoice = black;
        return this;
    }

    @Override
    public Builder setScanner(Scanner scanner) {
        this.scanner = scanner;
        return this;
    }

    private Player createPlayer(PlayerType choice, Color color) {
        return choice.createFactory(scanner).createPlayer(color);
    }

    private void addPieces(Board board) {
        placePieces(board, 0, STARTING_ROWS, Color.BLACK);
        placePieces(board, Board.SIZE - STARTING_ROWS, Board.SIZE, Color.WHITE);
    }

    private void placePieces(Board board, int firstRow, int endRow, Color color) {
        for (int row = firstRow; row < endRow; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if ((row + col) % 2 == 1) {
                    board.placePiece(new Position(row, col), pieceFactory.createPiece(color));
                }
            }
        }
    }
}
