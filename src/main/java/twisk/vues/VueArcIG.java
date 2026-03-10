package twisk.vues;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polyline;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.MondeIG;

public class VueArcIG extends Pane implements Observateur{
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * L'arc à afficher
     */
    private ArcIG arc;
    /**
     * Une ligne reliant les deux points de l'arc
     */
    private Line l;
    /**
     * Un triangle pour afficher une flèche
     */
    private Polyline p;

    /**
     * Constructeur de VueArcIG
     * @param monde le mondeIG
     * @param a l'ArcIG que l'on souhaite afficher
     */
    public VueArcIG(MondeIG monde, ArcIG a){
        this.monde = monde;
        this.monde.ajouterObservateur(this);
        this.arc = a;

        double departX = this.arc.getDepart().getPosX();
        double departY = this.arc.getDepart().getPosY();
        double arriveeX = this.arc.getArrivee().getPosX();
        double arriveeY = this.arc.getArrivee().getPosY();

        this.l = new Line(departX, departY, arriveeX, arriveeY);

        double tailleFleche = 12;
        double angle = Math.atan2(arriveeY - departY, arriveeX - departX);
        double sin = Math.sin(angle);
        double cos = Math.cos(angle);

        double fleche1X = arriveeX - tailleFleche * cos - tailleFleche * sin;
        double fleche1Y = arriveeY - tailleFleche * sin + tailleFleche * cos;
        double fleche2X = arriveeX - tailleFleche * cos + tailleFleche * sin;
        double fleche2Y = arriveeY - tailleFleche * sin - tailleFleche * cos;

        this.p = new Polyline(arriveeX, arriveeY, fleche1X, fleche1Y, fleche2X, fleche2Y, arriveeX, arriveeY);
        if (!this.monde.isSelected(this.arc)) {
            this.p.setStyle("-fx-stroke: blue; -fx-fill: blue");
            this.l.setStyle("-fx-stroke: blue; -fx-stroke-width: 2");
        } else {
            this.p.setStyle("-fx-stroke: red; -fx-fill: red");
            this.l.setStyle("-fx-stroke: red; -fx-stroke-width: 2");
        }
        p.setOnMouseClicked(new EcouteurArc(this.monde, this.arc));
        l.setOnMouseClicked(new EcouteurArc(this.monde, this.arc));
        this.getChildren().addAll(this.p, this.l);
    }

    /**
     * Fonction réagir
     */
    @Override
    public void reagir(){

    }
}
