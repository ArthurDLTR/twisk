package twisk;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import twisk.mondeIG.*;
import twisk.vues.*;

/* Diagramme de classe : 7JWMlI2q1y1NiJWwQXYww1U083Q8v0KAxmc_e3dibMzy0wjcS_9wkeC185NiNJ51J3jy3dMaZW4iuGHrxihYDm00 */
public class MainTwisk extends Application {
    @Override
    public void init(){}

    @Override
    public void start(Stage primaryStage) {
        MondeIG monde = new MondeIG();
        BorderPane root = new BorderPane();
        primaryStage.setTitle("Twisk");
        root.setTop(new VueMenu(monde));
        root.setCenter(new VueMondeIG(monde));
        root.setBottom(new VueOutils(monde));
        root.setStyle("-fx-background-color: lightgrey");
        primaryStage.setScene(new Scene(root, 1000, 1000));
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

}