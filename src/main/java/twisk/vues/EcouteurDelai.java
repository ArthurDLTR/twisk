package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import twisk.exceptions.TwiskException;
import twisk.mondeIG.MondeIG;

public class EcouteurDelai implements EventHandler {
    /**
     * le monde graphique
     */
    private MondeIG m;
    /**
     * Une boite de dialogue pour afficher un message
     */
    TextInputDialog dialog;

    /**
     * Constructeur d'EcouteurDelai
     * @param m le MondeIG
     */
    public EcouteurDelai(MondeIG m){
        this.m = m;
        this.dialog = new TextInputDialog("");
    }

    /**
     * Action liée à l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        try {
            String s = this.dialog.showAndWait().get();
            this.m.modifDelai(Integer.parseInt(s));
            this.m.removeAllSelected();
        } catch (TwiskException e){
            Alert a = new Alert(Alert.AlertType.ERROR, "Mauvaise valeur saisie");
            a.showAndWait();
        }
    }
}
