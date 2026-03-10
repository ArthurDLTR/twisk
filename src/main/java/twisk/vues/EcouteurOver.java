package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import twisk.mondeIG.MondeIG;

public class EcouteurOver implements EventHandler<DragEvent> {
    /**
     * le monde graphique
     */
    private MondeIG m;

    /**
     * Constructeur d'EcouteurOver
     * @param m le mondeIG
     */
    public EcouteurOver(MondeIG m){
        this.m = m;
    }

    /**
     * Action réalisée par l'écouteur
     * @param dragEvent un évènement de drag d'une Etape
     */
    @Override
    public void handle(DragEvent dragEvent) {
        Dragboard db = dragEvent.getDragboard();
        if (dragEvent.getGestureSource() != this && dragEvent.getDragboard().hasString()){
            dragEvent.acceptTransferModes(TransferMode.MOVE);
        }
        dragEvent.consume();
    }
}
