package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.util.Iterator;


public abstract class Etape implements Iterable<Etape>{
    /**
     * Une chaîne de caractère qui est le nom de l'étape
     */
    protected String nom;
    /**
     * Un singleton FabriqueNumero pour créer les identifiants des étapes
     */
    protected FabriqueNumero fb;
    /**
     * Un GestionnaireEtapes pour stocker les successeurs de l'étape
     */
    protected GestionnaireEtapes gestionnaire;
    /**
     * un entier qui est le numéro de l'étape
     */
    protected int numEtape;

    /**
     * Constructeur de la classe abstraite Etape
     * @param nom une chaîne de caractère
     */
    public Etape(String nom){
        this.nom = nom;
        this.gestionnaire = new GestionnaireEtapes();
        fb=FabriqueNumero.getInstance();
        numEtape=fb.getNumeroEtape();
    }

    /**
     * Permet d'ajouter des étapes dans le gestionnaire de l'étape
     * @param successeurs des Etape
     */
    public  void ajouterSuccesseur(Etape... successeurs){
        this.gestionnaire.ajouter(successeurs);
    }

    /**
     * Fonction abstraite pour savoir s'il s'agit ou non d'une activité
     * @return un booléen
     */
    public abstract boolean estUneActivite();

    /**
     * Fonction abstraite pour savoir s'il s'agit ou non d'un guichet
     * @return un booléen
     */
    public abstract boolean estUnGuichet();

    /**
     * Initialise un iterateur pour les Etape
     * @return un Iterator<Etape>
     */
    public Iterator<Etape>  iterator(){
        return gestionnaire.iterator();
    }

    /**
     * Construit une chaîne de caractère contenant les informations de l'étape
     * @return uen chaîne de caractère
     */
    public String toString() {
        return "Etape{" +
                "nom='" + nom + '\'' +
                '}';
    }

    /**
     * Fonction abstraite pour construire du code C
     * @return une chaîne de caractère
     */
    public abstract String toC();

    /**
     * Getter de l'attribut de numEtape
     * @return un entier
     */
    public int getNumEtape(){
        return this.numEtape;
    }

    /**
     * Getter de l'attribut nom
     * @return une chaîne de caractère
     */
    public String getNom(){
        return this.nom;
    }

    /**
     * Getter du gestionnaire de l'Etape
     * @return un GestionnaireEtapes
     */
    public GestionnaireEtapes getGestionnaire(){
        return this.gestionnaire;
    }

    /**
     * Getter du nombre de Successeurs de l'étape
     * @return un entier
     */
    public int nbSuccesseurs() {
        return this.gestionnaire.nbEtapes();
    }

    /**
     * Setter pour l'attribut numEtape
     * @param numEtape un entier
     */
    public void setNumEtape(int numEtape) {
        this.numEtape = numEtape;
    }
}