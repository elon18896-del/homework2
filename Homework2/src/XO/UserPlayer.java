// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

import java.util.Scanner;

public class UserPlayer extends Player {
    private static final int SLEEP_MS = 100;
    private final Scanner scanner;

    public UserPlayer(PlayerType type, Game game, Scanner scanner) {
        super(type, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            synchronized (game) {
                if (game.isGameOver()) {
                    return;
                }
                if (game.getFreeCells().isEmpty()) {
                    System.out.println("Board is full");
                    game.setGameOver(true);
                    return;
                }
            }
            if (game.getTurn() == type) {
                Cell cell = readCell(); // wait for input WITHOUT holding the lock
                synchronized (game) {
                    if (game.makeMove(type, cell)) {
                        System.out.println("Player " + type + " played:");
                        game.printBoard();
                    } else {
                        System.out.println("Illegal cell, try again");
                    }
                }
            } else {
                try {
                    Thread.sleep(SLEEP_MS); // not my turn yet
                } catch (InterruptedException e) {
                    return;
                }
            }
        }
    }

    private Cell readCell() {
        int max = Game.SIZE - 1;
        System.out.println("Player " + type + ", enter row and column (0-" + max + "):");
        return new Cell(readInt(), readInt());
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next(); // throw away input that is not a number
            System.out.println("Please enter a number:");
        }
        return scanner.nextInt();
    }
}
