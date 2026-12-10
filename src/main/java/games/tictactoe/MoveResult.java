package games.tictactoe;

/**
 * Ergebnis eines Zugversuchs.
 */
public enum MoveResult {
    /** Zug wurde gesetzt, Spiel läuft weiter. */
    OK,
    /** Zug wurde gesetzt und hat das Spiel beendet (Sieg oder Unentschieden). */
    GAME_OVER,
    /** Feld ist schon besetzt. Zug zählt nicht, gleiche Person bleibt dran. */
    OCCUPIED,
    /** Feldnummer außerhalb von 0 bis 8. */
    INVALID,
    /** Runde ist schon vorbei, es darf nicht mehr gesetzt werden. */
    ALREADY_OVER
}
