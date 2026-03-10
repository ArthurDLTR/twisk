package twisk.mondeIG;

public class PointDeControleIG {
    /**
     * Un entier qui est la position du point sur l'axe x
     */
    private int posX;
    /**
     * Un entier qui est la position du point sur l'axe y
     */
    private int posY;
    /**
     * Une chaîne de caractère qui est l'identifiant du point
     */
    private String id;
    /**
     * Une EtapeIG qui est l'EtapeIG qui contient le point
     */
    private EtapeIG etape;

    /**
     * Constructeur de PointDeControleIG
     * @param etape une EtapeIG
     * @param str une chaîne de caractère qui est l'identifiant du point
     * @param x un entier qui est la position sur l'axe x du point
     * @param y un entier qui est la position sur l'axe y du point
     */
    public PointDeControleIG (EtapeIG etape, String str, int x, int y){
        this.etape = etape;
        this.id = str;
        this.posX = x;
        this.posY = y;
    }

    /**
     * Getter de la position du point sur l'axe x
     * @return un entier qui est la position sur l'axe x
     */
    public int getPosX(){
        return this.posX;
    }

    /**
     * Getter de la position du point sur l'axe y
     * @return un entier qui est la position sur l'axe y
     */
    public int getPosY(){
        return this.posY;
    }

    /**
     * Setter de la position du point sur l'axe x
     * @param x un entier qui est la nouvelle position du point sur l'axe x
     */
    public void setPosX(int x){
        this.posX = x;
    }

    /**
     * Setter de la position du point sur l'axe y
     * @param y un entier qui est la nouvelle position sur l'axe y
     */
    public void setPosY(int y){
        this.posY = y;
    }

    /**
     * Getter de l'identifiant du point
     * @return une chaîne de caractère qui est l'id du point
     */
    public String getId(){
        return this.id;
    }

    /**
     * Getter de l'étape contenant le point
     * @return une EtapeIG
     */
    public EtapeIG getEtape(){
        return this.etape;
    }
}
