package arcade;

import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.shape.Rectangle;
import java.util.List;

/** Der Automat: Fenster, Raum, Menü, Wechsel zwischen den Screens. */
public class Arcade {
    private final Highscore ergebnisse = new Highscore();

    /** Baut das Hauptmenü auf und zeigt das Fenster. */
    public void start(Stage stage) {
        stage.setTitle("JAVENGERS");

        // Hintergrund mit Automat (vorläufig)
        ImageView hintergrund = new ImageView(
                new Image(getClass().getResourceAsStream("/hintergrund.png")));
        hintergrund.setX(-300); // Bild ragt links und rechts über das 800er-Feld
        hintergrund.setY(-150); // und oben und unten

        // Menüpunkte
        Text muenze = new Text("Münze einwerfen");
        muenze.setFill(Color.web("#ffd34f")); // gelb = ausgewählt
        muenze.setFont(Font.font(28));

        Text bestenliste = new Text("Bestenliste");
        bestenliste.setFill(Color.WHITE);
        bestenliste.setFont(Font.font(20));

        // Pfeil, startet neben "Münze einwerfen"
        Text pfeil = new Text("▶");
        pfeil.setFill(Color.web("#ffd34f"));
        pfeil.setFont(Font.font(36));
        pfeil.setX(257);
        pfeil.setY(273);

        Rectangle box = new Rectangle(283, 241, 234, 42); // x, y, Breite, Höhe
        box.setFill(Color.TRANSPARENT); // innen durchsichtig
        box.setStroke(Color.web("#ffd34f")); // gelber Rand
        box.setStrokeWidth(3);

        // Menü genau auf dem Bildschirm im Bild
        VBox menue = new VBox(20, muenze, bestenliste);
        menue.setLayoutX(250);
        menue.setLayoutY(179);
        menue.setPrefSize(300, 209);
        menue.setAlignment(Pos.CENTER);

        VBox highscoreBox = new VBox();
        highscoreBox.setLayoutX(250);
        highscoreBox.setLayoutY(179);
        highscoreBox.setPrefSize(300, 209);
        highscoreBox.setAlignment(Pos.CENTER);
        highscoreBox.setVisible(false);

        // Spielauswahl im Menü
        Text ticTacToe = new Text("Tic-Tac-Toe");
        ticTacToe.setFill(Color.WHITE);
        ticTacToe.setFont(Font.font(20));

        Text tangle = new Text("Tangle");
        tangle.setFill(Color.WHITE);
        tangle.setFont(Font.font(20));

        Text hangman = new Text("Hangman");
        hangman.setFill(Color.WHITE);
        hangman.setFont(Font.font(20));

        VBox jetonBox = new VBox(20, ticTacToe, tangle, hangman);
        jetonBox.setLayoutX(250);
        jetonBox.setLayoutY(179);
        jetonBox.setPrefSize(300, 209);
        jetonBox.setAlignment(Pos.CENTER);
        jetonBox.setVisible(false);

        Pane flaeche = new Pane(hintergrund, box, menue, pfeil, highscoreBox, jetonBox);
        flaeche.setPrefSize(800, 500);
        StackPane rahmen = new StackPane(new Group(flaeche));
        Scene scene = new Scene(rahmen, 800, 500);

        // Anpassen des Bildes, wenn sich die Größe ändert
        var zoom = Bindings.min(
                scene.widthProperty().divide(800),
                scene.heightProperty().divide(500));
        flaeche.scaleXProperty().bind(zoom);
        flaeche.scaleYProperty().bind(zoom);

        // Beide Menüpunkte in einem Array
        Text[] menuePunkte = { muenze, bestenliste };
        int[] auswahl = { 0 }; // welcher Punkt ist ausgewählt

        // Position und Größe des Pfeils für jeden Menüpunkt
        int[] pfeilX = { 257, 323 };
        int[] pfeilY = { 273, 324 };
        int[] pfeilGroesse = { 36, 26 };

        int[] boxX = { 283, 341 };
        int[] boxY = { 241, 297 };
        int[] boxBreite = { 234, 118 };
        int[] boxHoehe = { 42, 33 };

        scene.setOnKeyPressed(event -> {

            if (highscoreBox.isVisible()) {
                if (event.getCode() == KeyCode.ESCAPE) {
                    highscoreBox.setVisible(false); // Bestenliste zu
                    menue.setVisible(true); // Menü wieder da
                    pfeil.setVisible(true);
                    box.setVisible(true);
                }
                return;
            }

            if (jetonBox.isVisible()) {
                if (event.getCode() == KeyCode.ESCAPE) {
                    jetonBox.setVisible(false); // Bestenliste zu
                    menue.setVisible(true); // Menü wieder da
                    pfeil.setVisible(true);
                    box.setVisible(true);
                }
                return;
            }

            if (event.getCode() == KeyCode.DOWN) {
                auswahl[0]++;
                if (auswahl[0] >= menuePunkte.length) {
                    auswahl[0] = 0; // wieder nach oben
                }
            }

            if (event.getCode() == KeyCode.UP) {
                auswahl[0]--;
                if (auswahl[0] < 0) {
                    auswahl[0] = menuePunkte.length - 1; // nach unten
                }
            }

            // Enter bestätigt die Auswahl
            if (event.getCode() == KeyCode.ENTER) {
                if (auswahl[0] == 0) {
                    jetonBox.setVisible(true);
                    menue.setVisible(false);
                    pfeil.setVisible(false);
                    box.setVisible(false);
                } else {
                    highscoreBox.setVisible(true);
                    menue.setVisible(false);
                    pfeil.setVisible(false);
                    box.setVisible(false);
                }
            }

            // Farben aktualisieren und Pfeil bewegen
            for (int i = 0; i < menuePunkte.length; i++) {
                if (i == auswahl[0]) {
                    menuePunkte[i].setFill(Color.web("#ffd34f"));
                    pfeil.setX(pfeilX[i]);
                    pfeil.setY(pfeilY[i]);
                    pfeil.setFont(Font.font(pfeilGroesse[i]));
                    box.setX(boxX[i]);
                    box.setY(boxY[i]);
                    box.setWidth(boxBreite[i]);
                    box.setHeight(boxHoehe[i]);
                } else {
                    menuePunkte[i].setFill(Color.WHITE);
                }
            }

        });

        stage.setScene(scene); // Szene ins Fenster setzen
        stage.show();
    }
}