package twisk.outilsIG;

public class TailleComposants {
    /**
     * Un entier qui est la hauteur d'une activité
     */
    private static int hauteurAct;
    /**
     * Un entier qui est la largeur d'une activité
     */
    private static int largeurAct;
    /**
     * Un entier qui est la largeur de la box contenue dans une activité
     */
    private static int largeurActBox;
    /**
     * Un entier qui est la hauteur de la box contenue dans une activité
     */
    private static int hauteurActBox;
    /**
     * Un entier qui est la hauteur d'un guichet
     */
    private static int hauteurGui;
    /**
     * Un entier qui est la largeur d'un guichet
     */
    private static int largeurGui;
    /**
     * Un entier qui est la largeur d'une box contenue dans un guichet
     */
    private static int largeurGuiBox;
    /**
     * Un entier qui est la hauteur d'une box contenue dans un guichet
     */
    private static int hauteurGuiBox;
    /**
     * Un entier qui est la largeur d'une case de guichet
     */
    private static int largeurGuiCase;
    /**
     * Un entier qui est la hauteur d'une case de guichet
     */
    private static int hauteurGuiCase;
    /**
     * Un entier qui est l'arrondissement des éléments graphiques
     */
    private static int radius;
    /**
     * Un entier qui est la taille du rayon des clients
     */
    private static int rayonClient;
    /**
     * Une instance du singleton
     */
    private static TailleComposants instance;

    /**
     * Instanciation du singleton de TailleComposants
     * @return l'instance de TailleComposants
     */
    public static TailleComposants getInstance(){
        if(instance==null){
            instance = new TailleComposants();
            largeurAct = 200;
            hauteurAct = 100;
            largeurActBox = 180;
            hauteurActBox = 75;
            largeurGui = 400;
            hauteurGui = 80;
            largeurGuiBox = 220;
            hauteurGuiBox = 40;
            largeurGuiCase = 40;
            hauteurGuiCase = 40;
            radius = 15;
            rayonClient = 5;
        }
        return instance;
    }

    /**
     * Getter de la hauteur d'une activité
     * @return un entier
     */
    public int getHauteurAct(){
        return this.hauteurAct;
    }

    /**
     *  Getter de la largeur d'une activité
     * @return un entier
     */
    public int getLargeurAct(){
        return this.largeurAct;
    }

    /**
     * Getter de la hauteur d'une activité
     * @return un entier
     */
    public int getHauteurActBox(){
        return this.hauteurActBox;
    }

    /**
     * Getter de la largeur d'une box
     * @return un entier
     */
    public int getLargeurActBox(){
        return this.largeurActBox;
    }

    /**
     * Getter de la largeur d'un guichet
     * @return un entier
     */
    public static int getLargeurGui() {
        return largeurGui;
    }

    /**
     * Getter de la hauteur des box des guichets
     * @return un entier
     */
    public static int getHauteurGuiBox() {
        return hauteurGuiBox;
    }

    /**
     * Getter de la largeur des box des guichets
     * @return un entier
     */
    public static int getLargeurGuiBox() {
        return largeurGuiBox;
    }

    /**
     * Getter de la hauteur d'un guichet
     * @return un entier
     */
    public static int getHauteurGui() {
        return hauteurGui;
    }

    /**
     * Getter de la largeur d'une case d'un guichet
     * @return un entier
     */
    public static int getLargeurGuiCase(){
        return largeurGuiCase;
    }

    /**
     * Getter de la hauteur d'une case d'un guichet
     * @return un entier
     */
    public static int getHauteurGuiCase(){
        return hauteurGuiCase;
    }

    /**
     * Getter pour le radius des angles des éléments graphiques
     * @return un entier
     */
    public static int getRadius() {
        return radius;
    }

    /**
     * Getter pour le rayon des cercles représentants les clients
     * @return un entier
     */
    public static int getRayonClient() {
        return rayonClient;
    }
}
