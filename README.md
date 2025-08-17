# Chess Game

This is a simple Java-based chess game project. The project is structured to provide a clear separation of concerns, with classes representing the game logic, board, pieces, and players.

## Project Structure

```
chess-game
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── chess
│   │   │               ├── ChessGame.java
│   │   │               ├── Board.java
│   │   │               ├── Piece.java
│   │   │               └── Player.java
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── chess
│                       └── ChessGameTest.java
├── pom.xml
└── README.md
```

## Getting Started

To set up the project, ensure you have Java and Maven installed on your machine. Follow these steps:

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd chess-game
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

4. Run the chess game:
   ```
   mvn exec:java -Dexec.mainClass="com.example.chess.ChessGame"
   ```

## Features

- A fully functional chess game with a graphical representation of the board.
- Player turns are managed automatically.
- Validations for moves are implemented for each piece type.

## Testing

Unit tests are provided for the `ChessGame` class to ensure that the game initializes correctly and player turns are handled as expected. To run the tests, use the following command:

```
mvn test
````````

## Contributing

Contributions are welcome! Please feel free to submit a pull request or open an issue for any suggestions or improvements.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.
