//Alon Shnaiderman 213091473, Elon Sahalo 316143924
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
