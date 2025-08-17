public class Player {
    private String name;
    private String color;

    public Player(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public void makeMove(Board board, Piece piece, int targetX, int targetY) {
        if (piece.isValidMove(targetX, targetY)) {
            board.movePiece(piece, targetX, targetY);
        } else {
            throw new IllegalArgumentException("Invalid move for the piece.");
        }
    }
}