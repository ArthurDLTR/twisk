package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.shape.Arc;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

public class EcouteurArc implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG m;
    /**
     * Un arcIG
     */
    private ArcIG a;

    /**
     * Cosntructeur des ecouteurs pour les arcs
     * @param m le MondeIG
     * @param a l'ArcIG lié à l'écouteur
     */
    public EcouteurArc(MondeIG m, ArcIG a){
        this.m = m;
        this.a = a;
    }

    /**
     * Gestion de l'évènement lié à l'écouteur
     * @param event l'évènement réalisé par l'utilisateur
     */
    @Override
    public void handle(Event event) {
        if(this.m.isSelected(this.a)){
            //System.out.println("Arc déselectionné");
            this.m.removeSelected(this.a);
        } else {
            //System.out.println("Arc sélectionné");
            this.m.addSelected(this.a);
        }
    }
}
