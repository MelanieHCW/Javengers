package games;

import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

// Abmachung: Das muss jedes Spiel im Automaten können.
public interface Game {

    // Name des Spiels, z. B. für die Jeton-Wahl.
    String getName();

    // Startet eine neue Runde
    void start();

    // Die Spielfläche, immer 800x500 groß.
    Pane getView();

    // Der Automat gibt hier jede gedrückte Taste ans Spiel weiter.
    void handleKey(KeyCode key);

    // Pausiert die laufende Runde
    void pause();

    // Runde wird fortgesetzt
    void resume();

    // Runde beenden? true = ja, false = nein
    boolean isFinished();

    // Punkte für Bestenliste holen
    int[] getScores();

}
