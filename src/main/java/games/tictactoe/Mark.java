package games.tictactoe;

/**
 * Zeichen auf dem Spielfeld: X oder O.
 */
public enum Mark {
    X, O;

    /** Liefert das andere Zeichen (X -> O, O -> X). */
    public Mark other() {
        return this == X ? O : X;
    }
}
