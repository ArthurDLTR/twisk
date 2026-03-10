package twisk.vues;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import twisk.vues.*;
import twisk.mondeIG.*;

abstract class VueEtapeIG extends VBox implements Observateur{
    /**
     * L'EtapeIG à afficher
     */
    EtapeIG etape;
    /**
     * Le monde graphique
     */
    MondeIG monde;
    /**
     * Un label contenant le nom de l'étape
     */
    Label label;

    /**
     * Constructeur de VueEtapeIG
     * @param monde le mondeIG
     * @param etape l'Etape que l'on souhaitea fficher sur le monde graphique
     */
    public VueEtapeIG(MondeIG monde, EtapeIG etape){
        this.monde = monde;
        monde.ajouterObservateur(this);
        this.etape = etape;
        this.setId(this.etape.getIdentifiant());
        this.setOnDragDetected(new EcouteurDrag(this));
        this.setOnMouseClicked(new EcouteurEtape(this.monde, this.etape));
    }

    /**
     * Getter de l'Etape liée à la vue
     * @return
     */
    public EtapeIG getEtape(){
        return this.etape;
    }


    @Override
    public void reagir(){

    }
}