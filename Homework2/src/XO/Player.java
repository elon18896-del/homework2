// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

public abstract class Player implements Runnable {
    protected final PlayerType type;
    protected final Game game;

    public Player(PlayerType type, Game game) {
        this.type = type;
        this.game = game;
    }

    public PlayerType getType() {
        return type;
    }
}
