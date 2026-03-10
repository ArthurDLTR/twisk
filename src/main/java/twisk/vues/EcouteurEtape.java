package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import twisk.mondeIG.*;

public class EcouteurEtape implements EventHandler {
    /**
     * le monde graphique
     */
    private MondeIG monde;
    /**
     * L'EtapeIG sélectionnée
     */
    private EtapeIG etape;

    /**
     * Constructeur d'EcouteurEtape
     * @param monde le mondeIG
     * @param etape l'Etape que l'on veut séléctionner
     */
    public EcouteurEtape(MondeIG monde, EtapeIG etape){
        this.monde = monde;
        this.etape = etape;
    }
    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        if (this.monde.isSelected(this.etape)) {
            //System.out.println("Etape désélectionnée");
            this.monde.removeSelected(this.etape);
        } else {
            //System.out.println("Etape sélectionnée");
            this.monde.addSelected(this.etape);
        }
    }
}
