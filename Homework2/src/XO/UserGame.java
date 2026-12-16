// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

import java.util.Scanner;

// Version 2: the user plays X against an independent thread that plays O
public class UserGame extends Game {
    private final Scanner scanner;

    public UserGame(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Player[] createPlayers() {
        return new Player[] {
            new UserPlayer(PlayerType.X, this, scanner),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}
