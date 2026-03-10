package twisk.mondeIG;

public class GuichetIG extends EtapeIG {
    /**
     * Un entier qui est le nombre de jetons du guichet
     */
    private int nbJetons;

    /**
     * Constructeur du guichet
     * @param nom une chaîne de caractère
     * @param larg un entier qui est la largeur de l'étape
     * @param haut un entier qui est la hauteur
     */
    public GuichetIG(String nom, int larg, int haut){
        super("Guichet " + nom, larg, haut);
        nbJetons = 1;

        this.sensCirculation = true; // par défaut : à droite
    }

    /**
     * Getter pour savoir si l'étape est un guichet
     * @return true
     */
    @Override
    public Boolean estUnGuichet() {
        return true;
    }

    /**
     * Setter du nombre de jetons de l'étape
     * @param x le nouveau nombre de jetons
     */
    public void setNbJetons(int x){
        this.nbJetons = x;
    }

    /**
     * Getter du nombre de jetons du guichet
     * @return un entier qui est le nombre de jetons
     */
    public int getNbJetons(){
        return this.nbJetons;
    }

    /**
     * Getter du sens de circulation du guichet
     * @return true si le sens est vers la droite
     */
    public boolean getSensCirculation() {
        return sensCirculation;
    }
}
