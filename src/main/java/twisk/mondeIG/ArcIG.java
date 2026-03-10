package twisk.mondeIG;

public class ArcIG {
    /**
     * Un PointDeControleIG qui est le point de départ de l'arc
     */
    private PointDeControleIG depart;
    /**
     * Un PointDeControleIG qui est le point d'arrivée de l'arc
     */
    private PointDeControleIG arrivee;

    /**
     * Constructeur de ArcIG
     * @param p1 Le point de départ de l'arc
     * @param p2 Le point d'arrivée de l'arc
     */
    public ArcIG(PointDeControleIG p1, PointDeControleIG p2){
        this.depart = p1;
        this.arrivee = p2;
    }

    /**
     * Getter du point de départ de l'arc
     * @return un PointDeControleIG
     */
    public PointDeControleIG getDepart() {
        return this.depart;
    }

    /**
     * Getter du point d'arrivée de l'arc
     * @return un PointDeControleIG
     */
    public PointDeControleIG getArrivee() {
        return this.arrivee;
    }
}
