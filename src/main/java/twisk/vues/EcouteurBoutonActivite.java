package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import twisk.mondeIG.*;

public class EcouteurBoutonActivite implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG monde;

    /**
     * Constructeur EcouteurBoutonActivite
     * @param monde le MondeIG
     */
    public EcouteurBoutonActivite(MondeIG monde){
        this.monde = monde;
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        this.monde.ajouter("Activite");
    }
}