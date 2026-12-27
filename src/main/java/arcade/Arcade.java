package arcade;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage; //Stage holt das Fenster

/** Der Automat: Fenster, Raum, Menü, Wechsel zwischen den Screens. */
public class Arcade {
    public void start(Stage stage) {
        stage.setTitle("JAVENGERS");

        Rectangle bildschirm = new Rectangle(250, 100, 300, 250); // x, y, Breite, Höhe
        bildschirm.setFill(Color.web("#0d0b1a"));
        Pane flaeche = new Pane(bildschirm);// Fläche mit dem Rechteck
        Scene scene = new Scene(flaeche, 800, 500);// Fenster 800 x 500

        stage.setScene(scene);// Szene ins Fenster setzen
        stage.show();
    }
}
