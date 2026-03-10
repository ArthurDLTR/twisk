package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import twisk.mondeIG.MondeIG;

public class EcouteurBoutonGuichet implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG monde;

    /**
     * Constructeur d'EcouteurBoutonGuichet
     * @param monde le MondeIG
     */
    public EcouteurBoutonGuichet(MondeIG monde){
        this.monde = monde;
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        this.monde.ajouter("Guichet");
    }
}
