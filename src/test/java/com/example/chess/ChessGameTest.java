import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChessGameTest {
    private ChessGame chessGame;

    @BeforeEach
    void setUp() {
        chessGame = new ChessGame();
    }

    @Test
    void testGameInitialization() {
        assertNotNull(chessGame);
        assertTrue(chessGame.isGameInitialized());
    }

    @Test
    void testPlayerTurns() {
        Player player1 = new Player("Alice", "White");
        Player player2 = new Player("Bob", "Black");
        chessGame.setPlayers(player1, player2);
        
        assertEquals(player1, chessGame.getCurrentPlayer());
        chessGame.nextTurn();
        assertEquals(player2, chessGame.getCurrentPlayer());
    }

    @Test
    void testValidMove() {
        // Assuming the Board and Piece classes have been implemented
        Piece piece = new Pawn("White");
        chessGame.getBoard().placePiece(piece, "e2");
        
        assertTrue(chessGame.movePiece("e2", "e4"));
        assertEquals(piece, chessGame.getBoard().getPiece("e4"));
    }

    @Test
    void testInvalidMove() {
        Piece piece = new Pawn("White");
        chessGame.getBoard().placePiece(piece, "e2");
        
        assertFalse(chessGame.movePiece("e2", "e5")); // Invalid move for a pawn
    }
}