// Name: ________  ID: ________
// Name: ________  ID: ________
package XO;

public enum PlayerType {
    X, O;

    public PlayerType other() {
        return this == X ? O : X;
    }
}
