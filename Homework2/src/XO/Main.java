// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose game: 1 - computer vs computer, 2 - you vs computer");
        String choice = scanner.next();
        while (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Please enter 1 or 2:");
            choice = scanner.next();
        }

        Game game = choice.equals("1") ? new SelfGame() : new UserGame(scanner);
        Player[] players = game.createPlayers();
        game.printBoard();
        game.play(players[0], players[1]); // returns only after both threads finished

        if (game.getWinner() != null) {
            System.out.println("The winner is " + game.getWinner());
        } else {
            System.out.println("It's a draw");
        }
        scanner.close();
    }
}
