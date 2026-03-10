package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import twisk.mondeIG.MondeIG;

public class EcouteurEffacer implements EventHandler {
    /**
     * le monde graphique
     */
    private MondeIG m;

    /**
     * Constructeur d'EcouteurEffacer
     * @param m le MondeIG
     */
    public EcouteurEffacer(MondeIG m){
        this.m = m;
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        this.m.removeAllSelected();
    }
}
