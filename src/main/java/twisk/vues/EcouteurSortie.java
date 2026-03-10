package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import twisk.mondeIG.MondeIG;

public class EcouteurSortie implements EventHandler {
    /**
     * Le monde graphique
     */
    private MondeIG m;
    /**
     * Une fenetre pour afficher un message
     */
    Alert a;

    /**
     * Constructeur d'EcouteurSortie
     * @param m le mondeIG
     */
    public EcouteurSortie(MondeIG m){
        this.m = m;
        a= new Alert(Alert.AlertType.INFORMATION, "Un guichet ne peut pas être désigné comme sortie");
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        boolean gui = false;
        for (int i = 0; i < this.m.getEtapesSelected().size(); i++) {
            if(this.m.getEtapesSelected().get(i).estUnGuichet()){
                gui = true;
            }
            if (this.m.estUneSortie(this.m.getEtapesSelected().get(i))) {
                //System.out.println("Etape n'est plus une sortie");
                this.m.removeSortie(this.m.getEtapesSelected().get(i));
            } else {
                //System.out.println("Etape désignée comme une sortie");
                this.m.addSortie(this.m.getEtapesSelected().get(i));
            }
        }
        // Si un guichet est sélectionnée pour être une sortie, on prévient l'utilisateur
        if(gui){
            this.a.showAndWait();
        }
        // On enlève les étapes sélectionnées
        this.m.removeAllSelected();
    }
}