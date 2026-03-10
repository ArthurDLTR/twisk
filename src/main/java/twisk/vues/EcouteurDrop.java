package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import twisk.mondeIG.MondeIG;

public class EcouteurDrop implements EventHandler<DragEvent> {
    /**
     * le monde graphique
     */
    private MondeIG m;
    /**
     * Une vue du monde graphique
     */
    private VueMondeIG vue;

    /**
     * Constructeur d'EcouteurDrop
     * @param m le mondeIG
     * @param v la vue de l'Etape que l'on dépose
     */
    public EcouteurDrop(MondeIG m, VueMondeIG v){
        this.m = m;
        this.vue = v;
    }

    /**
     * Action réalisé par l'écouteur
     * @param dragEvent un évènement de drag
     */
    @Override
    public void handle(DragEvent dragEvent) {
        //System.out.println("Etape droppée");
        Dragboard db = dragEvent.getDragboard();
        if (dragEvent.getGestureSource() != this && dragEvent.getDragboard().hasString()){
            String id = db.getString();
            VueEtapeIG vueEtape = (VueEtapeIG) this.vue.lookup("#" + id);
            if (vueEtape != null){
                this.m.moveEtape(vueEtape.getEtape(), (int) dragEvent.getSceneX() - vueEtape.getEtape().getLargeur()/2, (int) dragEvent.getSceneY() - vueEtape.getEtape().getHauteur()/2);
                dragEvent.setDropCompleted(true);
            } else {
                dragEvent.setDropCompleted(false);
            }
        }
        dragEvent.consume();
        this.m.notifierObservateurs();
    }
}
