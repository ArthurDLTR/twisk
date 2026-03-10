package twisk.vues;

import javafx.application.Platform;
import javafx.scene.layout.Pane;
import twisk.mondeIG.*;
import twisk.outilsIG.FabriqueIdentifiant;

public class VueMondeIG extends Pane implements Observateur{
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * Une instance de FabriqueIdentifiant
     */
    private FabriqueIdentifiant fab;

    /**
     * Constructeur VueMondeIG
     * @param monde le mondeIG que l'on souhaite afficher
     */
    public VueMondeIG (MondeIG monde){
        this.monde = monde;
        this.fab = this.fab.getInstance();
        this.monde.ajouterObservateur(this);
        this.reagir();
        this.setOnDragOver(new EcouteurOver(this.monde));
        this.setOnDragDropped(new EcouteurDrop(this.monde, this));
    }

    /**
     * Fonction de raffraichissement de l'affichage du monde à chaque évènement qui a lieu
     */
    @Override
    public void reagir(){
        Runnable r = new Runnable() {
            @Override
            public void run() {
                getChildren().clear();
                for (ArcIG a : monde.getArcs()){
                    getChildren().add(new VueArcIG(monde, a));
                }
                for (EtapeIG e : monde){
                    //System.out.println(e.getNom());
                    if (e.estUneActivite()) {
                        getChildren().add(new VueActiviteIG(monde, e));
                    } else if (e.estUnGuichet()){
                        getChildren().add(new VueGuichetIG(monde, e));
                    }
                    for(PointDeControleIG p : e){
                        getChildren().add(new VuePointDeControleIG(monde, e, p));
                    }
                }
            }
        };
        if(Platform.isFxApplicationThread()){
            r.run();
        } else {
            Platform.runLater(r);
        }
    }
}