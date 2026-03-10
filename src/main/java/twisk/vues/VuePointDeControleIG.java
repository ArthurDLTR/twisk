package twisk.vues;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.PointDeControleIG;

import java.awt.*;

public class VuePointDeControleIG extends Circle implements Observateur {
    /**
     * L'etape contenant le point de controle
     */
    EtapeIG etape;
    /**
     * Le monde graphique
     */
    MondeIG monde;

    /**
     * Constructeur VuePointDeControleIG
     * @param monde le mondeIG
     * @param etape l'Etape qui contient le point
     * @param point le Point que l'on souahite afficher
     */
    public VuePointDeControleIG(MondeIG monde, EtapeIG etape, PointDeControleIG point){
        this.monde = monde;
        this.etape = etape;
        this.setFill(Color.web("#4578F9"));
        this.setCenterX(point.getPosX());
        this.setCenterY(point.getPosY());
        this.setRadius(5);
        this.setOnMouseClicked(new EcouteurPoint(this.monde, point));
    }

    /**
     * Fonction réagir
     */
    @Override
    public void reagir() {

    }
}
