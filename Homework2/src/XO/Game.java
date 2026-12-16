// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

import java.util.ArrayList;
import java.util.List;

// The shared object: both player threads use the same Game.
// Every method that touches shared state is synchronized on "this".
public abstract class Game {
    public static final int SIZE = 5;
    public static final int WIN_LENGTH = 4;

    private final PlayerType[][] gameBoard = new PlayerType[SIZE][SIZE]; // null = free cell
    private PlayerType turn = PlayerType.X;
    private PlayerType winner = null;
    private boolean gameOver = false;

    // Each version of the game decides which players take part in it
    public abstract Player[] createPlayers();

    // Starts both threads and waits until both of them finish
    public void play(Player player1, Player player2) throws InterruptedException {
        Thread t1 = new Thread(player1);
        Thread t2 = new Thread(player2);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public synchronized void printBoard() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                System.out.print((gameBoard[row][col] == null ? "." : gameBoard[row][col]) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public synchronized PlayerType getTurn() {
        return turn;
    }

    public synchronized PlayerType getWinner() {
        return winner;
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public synchronized PlayerType getCell(int row, int col) {
        return gameBoard[row][col];
    }

    public synchronized List<Cell> getFreeCells() {
        List<Cell> free = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (gameBoard[row][col] == null) {
                    free.add(new Cell(row, col));
                }
            }
        }
        return free;
    }

    // Tries to make a move. Returns false if the move is illegal.
    // Check + mark + win check + turn switch are one atomic operation.
    public synchronized boolean makeMove(PlayerType type, Cell cell) {
        int row = cell.getRow();
        int col = cell.getCol();
        if (gameOver || turn != type || !isInside(row, col) || gameBoard[row][col] != null) {
            return false;
        }
        gameBoard[row][col] = type;
        if (hasWon(type)) {
            winner = type;
            gameOver = true;
        }
        turn = type.other();
        return true;
    }

    private boolean isInside(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    private boolean hasWon(PlayerType type) {
        // right, down, diagonal down-right, diagonal down-left
        int[][] directions = { { 0, 1 }, { 1, 0 }, { 1, 1 }, { 1, -1 } };
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                for (int[] d : directions) {
                    if (isSequence(type, row, col, d[0], d[1])) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Are there WIN_LENGTH marks of this type, starting at (row, col) in the given direction?
    private boolean isSequence(PlayerType type, int row, int col, int dRow, int dCol) {
        for (int i = 0; i < WIN_LENGTH; i++) {
            int r = row + i * dRow;
            int c = col + i * dCol;
            if (!isInside(r, c) || gameBoard[r][c] != type) {
                return false;
            }
        }
        return true;
    }
}
