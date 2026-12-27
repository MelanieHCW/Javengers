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

/** Der Automat: Fenster, Raum, Menü, Wechsel zwischen den Screens. */
public class Arcade {
    public void start(Stage stage) {
        stage.setTitle("JAVENGERS");

        // Bildschirm
        Rectangle bildschirm = new Rectangle(250, 100, 300, 250); // x, y, Breite, Höhe
        bildschirm.setFill(Color.web("#0d0b1a"));

        // Menüpunkte
        Text muenze = new Text("Münze einwerfen");
        muenze.setFill(Color.web("#ffd34f"));
        muenze.setFont(Font.font(28));

        Text bestenliste = new Text("Bestenliste");
        bestenliste.setFill(Color.WHITE);
        bestenliste.setFont(Font.font(20));

        Text einstellungen = new Text("Einstellungen");
        einstellungen.setFill(Color.WHITE);
        einstellungen.setFont(Font.font(20));

        // Stapelt die Texte untereinander und zentriert sie
        VBox menue = new VBox(20, muenze, bestenliste, einstellungen);
        menue.setLayoutX(250);
        menue.setLayoutY(100);
        menue.setPrefSize(300, 250);
        menue.setAlignment(Pos.CENTER);

        Pane flaeche = new Pane(bildschirm, menue);
        Scene scene = new Scene(flaeche, 800, 500);

       
        
        stage.setScene(scene);
        stage.show();
    }
}