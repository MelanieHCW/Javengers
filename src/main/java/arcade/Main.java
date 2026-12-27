package arcade;
import javafx.application.Application;
import javafx.stage.Stage;

/** Startpunkt der App. */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Arcade arcade = new Arcade();
        arcade.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }


}