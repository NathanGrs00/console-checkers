package builder;

import facade.GameFacade;
import factory.PlayerType;

import java.util.Scanner;

public interface Builder {
    Builder forcedCapture(boolean enable);
    Builder setPlayers(PlayerType white, PlayerType black);
    Builder setScanner(Scanner scanner);
    GameFacade build();
}