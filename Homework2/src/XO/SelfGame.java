// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

// Version 1: both players are independent threads
public class SelfGame extends Game {
    @Override
    public Player[] createPlayers() {
        return new Player[] {
            new SelfPlayer(PlayerType.X, this),
            new SelfPlayer(PlayerType.O, this)
        };
    }
}
