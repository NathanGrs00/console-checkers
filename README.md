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
These classes are agreed on before the work is split, so both sides can work in parallel.

```mermaid
classDiagram
    class Color {
        <<enumeration>>
        WHITE
        BLACK
    }
    class Position {
        +int row
        +int col
    }
    class Move {
        +Position from
        +Position to
    }
    class Piece {
        <<interface>>
        +getColor() Color
        +canMoveBackward() boolean
        +getSymbol() char
    }
    class Board {
        +getPiece(Position) Piece
        +placePiece(Position, Piece)
        +movePiece(Move)
        +removePiece(Position)
        +legalMoves(Color) List~Move~
        +copy() Board
    }
    class MoveStrategy {
        <<interface>>
        +chooseMove(Board, Color) Move
    }

    Board o-- Piece : holds
    Piece --> Color
    Move --> Position
    MoveStrategy ..> Move : returns
    MoveStrategy ..> Board : reads
```

# Team

| Name | GitHub |
|---|---|
| Nathan | [@NathanGrs00](https://github.com/NathanGrs00) |
| Elmar | [@ellemaj](https://github.com/ellemaj) |
