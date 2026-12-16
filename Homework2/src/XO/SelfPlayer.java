// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {
    private static final int SLEEP_MS = 500;
    private final Random random = new Random();

    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(SLEEP_MS); // sleep WITHOUT holding the lock
            } catch (InterruptedException e) {
                return;
            }
            synchronized (game) { // check the turn, choose, mark and print as one unit
                if (game.isGameOver()) {
                    return;
                }
                List<Cell> free = game.getFreeCells();
                if (free.isEmpty()) {
                    System.out.println("Board is full");
                    game.setGameOver(true);
                    return;
                }
                if (game.getTurn() == type) {
                    Cell cell = free.get(random.nextInt(free.size()));
                    game.makeMove(type, cell);
                    System.out.println("Player " + type + " played:");
                    game.printBoard();
                }
            }
        }
    }
}
