//Alon Shnaiderman 213091473, Elon Sahalo 316143924
package XO;

public enum PlayerType {
    X, O;

    public PlayerType other() {
        return this == X ? O : X;
    }
}
