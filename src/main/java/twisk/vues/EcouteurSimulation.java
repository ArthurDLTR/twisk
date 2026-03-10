package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import twisk.exceptions.MondeException;
import twisk.mondeIG.SimulationIG;
import twisk.outils.ThreadsManager;

public class EcouteurSimulation implements EventHandler {
    /**
     * Une simulation du monde
     */
    private SimulationIG simu;
    /**
     * Une fenetre pour afficher un message
     */
    Alert a;

    /**
     * Constructeur d'EcouteurSimu
     * @param s la SimulationIG liée au monde
     */
    public EcouteurSimulation(SimulationIG s){
        simu = s;
        a = new Alert(Alert.AlertType.INFORMATION, "Monde invalide pour pouvoir lancer la simulation");
    }

    /**
     * Action réalisée par l'écouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event){
        if(simu.getMonde().getSimuActive()){
            ThreadsManager.getInstance().detruireTout();
            System.gc();
            System.runFinalization();
            simu.getMonde().setSimuActive(false);
            simu.getMonde().notifierObservateurs();
        } else {
            try {
                System.gc();
                System.runFinalization();
                this.simu.simuler();
                this.simu.getMonde().notifierObservateurs();

            } catch (MondeException e) {
                this.a.showAndWait();
            }
        }
    }
}
