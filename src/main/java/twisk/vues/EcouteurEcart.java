package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.MondeIG;

public class EcouteurEcart implements EventHandler {
    /**
     * le monde graphique
     */
    private MondeIG m;
    /**
     * Une boite de dialogue
     */
    TextInputDialog dialog;

    /**
     * Constructeur d'EcouteurEcart
     * @param m le MondeIG
     */
    public EcouteurEcart(MondeIG m){
        this.m = m;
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
            this.m.modifEcart(Integer.parseInt(s));
            this.m.removeAllSelected();
        } catch (TwiskException e){
            Alert a = new Alert(Alert.AlertType.ERROR, "Mauvaise valeur saisie");
            a.showAndWait();
        }
    }
}
