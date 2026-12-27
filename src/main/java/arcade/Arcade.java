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

/** Der Automat: Fenster, Raum, Menü, Wechsel zwischen den Screens. */
public class Arcade {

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

        // Menü genau auf dem Bildschirm im Bild
        VBox menue = new VBox(20, muenze, bestenliste);
        menue.setLayoutX(250);
        menue.setLayoutY(179);
        menue.setPrefSize(300, 209);
        menue.setAlignment(Pos.CENTER);

        Pane flaeche = new Pane(hintergrund, menue);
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
        Text[] menuePunkte = {muenze, bestenliste};
        int[] auswahl = {0}; // welcher Punkt ist ausgewählt

        scene.setOnKeyPressed(event -> {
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
                    System.out.println("Münze eingeworfen"); // später: Jetons
                } else {
                    System.out.println("Bestenliste"); // später: Bestenliste
                }
            }

            // Farben aktualisieren
            for (int i = 0; i < menuePunkte.length; i++) {
                if (i == auswahl[0]) {
                    menuePunkte[i].setFill(Color.web("#ffd34f"));
                } else {
                    menuePunkte[i].setFill(Color.WHITE);
                }
            }
        });

        stage.setScene(scene); // Szene ins Fenster setzen
        stage.show();
    }
}