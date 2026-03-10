package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import twisk.mondeIG.MondeIG;

public class EcouteurEntree implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG m;

    /**
     * Constructeur d'EcouteurEntree
     * @param m le mondeIG
     */
    public EcouteurEntree(MondeIG m){
        this.m = m;
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        for(int i = 0; i < this.m.getEtapesSelected().size(); i++) {
            if (this.m.estUneEntree(this.m.getEtapesSelected().get(i))) {
                //System.out.println("Etape n'est plus une entrée");
                this.m.removeEntree(this.m.getEtapesSelected().get(i));
            } else {
                //System.out.println("Etape désignée comme entrée");
                this.m.addEntree(this.m.getEtapesSelected().get(i));
            }
            this.m.removeAllSelected();
        }
    }
}
