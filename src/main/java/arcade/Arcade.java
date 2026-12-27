package arcade;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.layout.StackPane;
import javafx.beans.binding.Bindings;

/** Der Automat: Fenster, Raum, Menü, Wechsel zwischen den Screens. */
public class Arcade {
    public void start(Stage stage) {
        stage.setTitle("JAVENGERS");

        // Bildschirm
        Rectangle bildschirm = new Rectangle(250, 100, 300, 250); // x, y, Breite, Höhe
        bildschirm.setFill(Color.web("#0d0b1a"));

        // Menüpunkte
        Text muenze = new Text("Münze einwerfen");
        muenze.setFill(Color.web("#ffd34f")); // gelb = ausgewählt
        muenze.setFont(Font.font(28));

        Text bestenliste = new Text("Bestenliste");
        bestenliste.setFill(Color.WHITE);
        bestenliste.setFont(Font.font(20));

        // Stapelt die Texte untereinander und zentriert sie
        VBox menue = new VBox(20, muenze, bestenliste);
        menue.setLayoutX(250);
        menue.setLayoutY(100);
        menue.setPrefSize(300, 250);
        menue.setAlignment(Pos.CENTER);

        Pane flaeche = new Pane(bildschirm, menue); // Fläche mit Rechteck und Menü
        flaeche.setPrefSize(800, 500);
        StackPane rahmen = new StackPane(new Group(flaeche));
        Scene scene = new Scene(rahmen, 800, 500);

        // Anpassen des Bildes wenn sich die Größe ändert
        var zoom = Bindings.min(
                scene.widthProperty().divide(800),
                scene.heightProperty().divide(500));
        flaeche.scaleXProperty().bind(zoom);
        flaeche.scaleYProperty().bind(zoom);

        // Beide Menüpunkte in einem Array
        Text[] menuePunkte = { muenze, bestenliste };
        int[] auswahl = { 0 }; // welcher Punkt ist ausgewählt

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
                System.out.println("Enter gedrückt: " + auswahl[0]);
                menuePunkte[auswahl[0]].setText("Ausgewählt!");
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