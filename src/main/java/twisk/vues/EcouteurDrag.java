package twisk.vues;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.outilsIG.FabriqueIdentifiant;

public class EcouteurDrag implements EventHandler {
    /**
     * Une vue d'EtapeIG
     */
    private VueEtapeIG v;

    /**
     * Constructeur d'EcouteurDrag
     * @param v l'étape que l'on cherche à déplacer
     */
    public EcouteurDrag(VueEtapeIG v){
        this.v = v;
    }

    /**
     * Action réalisé par l'ecouteur
     * @param event un évènement
     */
    @Override
    public void handle(Event event) {
        //System.out.println("Drag de l'étape");
        Dragboard db = this.v.startDragAndDrop(TransferMode.ANY);
        ClipboardContent content = new ClipboardContent();
        content.putString(this.v.getEtape().getIdentifiant());
        db.setContent(content);
        event.consume();
    }
}
