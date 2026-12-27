package arcade;

import java.util.List;

import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

// Abmachung: Das muss jedes Spiel im Automaten können.
public interface ArcadeGame {

    // Karte des Spiels für die Jeton-Wahl
    GameInfo info();

    // Startet eine neue Runde
    void start();

    // Startet eine neue Runde und gibt die Spielfläche zurück, immer 800x500 groß.
    Pane start(List<Player> players, GameHost host);

    // Der Automat gibt hier jede gedrückte Taste ans Spiel weiter.
    void handleKey(KeyCode key);

    // Pausiert die laufende Runde
    void pause();

    // Runde wird fortgesetzt
    void resume();

    // Beendet das spiel
    void stop();
}
