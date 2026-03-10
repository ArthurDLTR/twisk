package twisk.vues;

import javafx.animation.PauseTransition;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.util.Duration;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.PointDeControleIG;

public class EcouteurPoint implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * Le point de controle sélectionné
     */
    private PointDeControleIG point;
    /**
     * Une boite de dialogue
     */
    Alert alert;

    /**
     * Constructeur d'EcouteurPoint
     * @param monde le mondeIG
     * @param p le PointDeControleIG qu'on souhaite utilisé pour faire un arc
     */
    public EcouteurPoint(MondeIG monde, PointDeControleIG p){
        this.monde = monde;
        this.point = p;
        this.alert = new Alert(Alert.AlertType.INFORMATION, "Arc invalide");
    }

    /**
     * Action réalisée par l'écouteur
     * @param e un évènement
     */
    @Override
    public void handle(Event e){
        try {
            this.monde.setPdc(this.point);
            PauseTransition wait = new PauseTransition(Duration.seconds(5));
            wait.setOnFinished((event) -> {
                Button btn = (Button)alert.getDialogPane().lookupButton(ButtonType.OK);
                btn.fire();
            });
            wait.play();

        } catch (TwiskException exception) {
            // Si l'arc ne peut pas être créé on prévient l'utilisateur
            this.alert.showAndWait();
        }
    }
}
