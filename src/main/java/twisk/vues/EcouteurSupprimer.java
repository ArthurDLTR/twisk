package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.TextInputDialog;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

import javafx.event.Event;

public class EcouteurSupprimer implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG monde;

    /**
     * Constructeur d'EcouteurSupprimer
     * @param m le mondeIG
     */
    public EcouteurSupprimer(MondeIG m){
        this.monde = m;
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        this.monde.deleteSelected();
    }
}
