# Console Checkers
This project is a duo Java console application.
It's a game of checkers played in the console: human vs human, human vs computer or computer vs computer, on an 8×8 board with captures, multi-jumps and kings.

# Design Patterns
This repository uses creational, structural and behavioral design patterns from [refactoring.guru](https://refactoring.guru/design-patterns):

| Category | Pattern | Issue |
|---|---|---|
| Creational | [Builder](https://refactoring.guru/design-patterns/builder) | [#1 Set up a ready-to-play game](https://github.com/NathanGrs00/console-checkers/issues/1) |
| Creational | [Factory Method](https://refactoring.guru/design-patterns/factory-method) | [#4 Create pieces and players](https://github.com/NathanGrs00/console-checkers/issues/4) |
| Structural | [Facade](https://refactoring.guru/design-patterns/facade) | [#2 One simple entry point for the console UI](https://github.com/NathanGrs00/console-checkers/issues/2) |
| Structural | [Decorator](https://refactoring.guru/design-patterns/decorator) | [#5 Promote pieces to kings](https://github.com/NathanGrs00/console-checkers/issues/5) |
| Behavioral | [State](https://refactoring.guru/design-patterns/state) | [#3 Manage the game flow](https://github.com/NathanGrs00/console-checkers/issues/3) |
| Behavioral | [Strategy](https://refactoring.guru/design-patterns/strategy) | [#6 Choose moves for human and computer players](https://github.com/NathanGrs00/console-checkers/issues/6) |

## Shared classes agreement
These classes are agreed on before the work is split, so both sides can work in parallel. They live in the `model` package.

```mermaid
classDiagram
    class Color {
        <<enumeration>>
        WHITE
        BLACK
        +getOpponent() Color
    }
    class Position {
        -int row
        -int col
        +getRow() int
        +getCol() int
        +equals(Object) boolean
    }
    class Move {
        -Position from
        -Position to
        +getFrom() Position
        +getTo() Position
        +isCapture() boolean
        +equals(Object) boolean
    }
    class Piece {
        <<interface>>
        +getColor() Color
        +canMoveBackward() boolean
        +getSymbol() char
    }
    class Man {
        -Color color
    }
    class Board {
        +int SIZE$
        +getPiece(Position) Piece
        +placePiece(Position, Piece)
        +movePiece(Move)
        +removePiece(Position)
        +legalMoves(Color) List~Move~
        +capturesFromPosition(Position) List~Move~
        +copy() Board
    }
    class MoveStrategy {
        <<interface>>
        +chooseMove(Board, List~Move~, Color) Move
    }

    Board o-- Piece : holds
    Man ..|> Piece
    Piece --> Color
    Move --> Position
    MoveStrategy ..> Move : returns
    MoveStrategy ..> Board : reads
```

## Game flow (State pattern)
The game moves through these states. White always starts; a capture that can be continued with the same piece leads to a multi-jump before the turn passes.

![State diagram of the game flow](docs/state-diagram.png)

# Team

| Name | GitHub |
|---|---|
| Nathan | [@NathanGrs00](https://github.com/NathanGrs00) |
| Elmar | [@ellemaj](https://github.com/ellemaj) |
