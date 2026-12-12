package games.tangle;

/** Was kann der Zug für ein Ergebnis haben? */
public enum MoveResult {
    OK,             // OK
    GAME_OVER,      // gesetzt, danach kann keiner mehr ziehen
    OUTSIDE,        // außerhalb des Feldes, Zug zählt nicht
    BLOCKED,        // Hindernis oder Linie im Weg, Zug zählt nicht
    ALREADY_OVER    // Runde schon vorbei
}