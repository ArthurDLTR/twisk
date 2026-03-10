package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.MondeIG;

public class EcouteurRenommer implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * Une boite de dialogue
     */
    private TextInputDialog dialog;

    /**
     * Constructeur d'EcouteurREnommer
     * @param m le mondeIG
     */
    public EcouteurRenommer(MondeIG m){
        this.monde = m;
        this.dialog = new TextInputDialog("");
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        try {
            String s = this.dialog.showAndWait().get();
            this.monde.renommer(s);
            this.monde.removeAllSelected();
            this.monde.notifierObservateurs();
        } catch (TwiskException e){
            Alert a = new Alert(Alert.AlertType.ERROR, "Impossible de renommer plusieurs activités");
            a.showAndWait();
        }
    }
}
