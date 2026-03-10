package twisk.monde;

public class Guichet extends Etape{
    /**
     * un entier qui est le nombre de jetons du guichet
     */
    private int nbJetons;
    /**
     * un entier qui est le numéro de sémaphore du guichet
     */
    private int numSemaphore;
    /**
     * Constructeur Sous-Classe Guichet
     * @param nom une chaîne de caractère qui contient le nom du guichet
     */

    public Guichet(String nom){
        super(nom);
    }

    /**
     * Constructeur Sous-Classe Guichet
     * @param nom une chaîne de caractère contenant le nom du guichet
     * @param nb un entier qui représente le nombre de jetons du guichet
     */
    public Guichet(String nom, int nb){
        super(nom);
        this.nbJetons = nb;
        numSemaphore=fb.getNumeroSemaphore();
    }

    /**
     * Détermine s'il s'agit d'un guichet ou non
     * @return un booléen pour savoir s'il s'agit d'un guichet
    */
    @Override
    public boolean estUnGuichet(){
        return true;
    }

    /**
     * Détermine s'il s'agit d'une activté ou non
     * @return fun booléen pour savoir s'il s'agit d'une activité
     */
    @Override
    public boolean estUneActivite(){
        return false;
    }

    /**
     * Informations du Guichet
     * @return une chaîne de caractère avec toutes les informations du guichet
     */
    public String toString() {
        return nom + " : " + nbJetons + " jetons";
    }

    /**
     * Créer du code C pour client.c
     * @return une chaîne de caractère qui adapte les informations du guichet pour créer un code en C utilisable dans client.c
     */
    @Override
    public String toC() {
        StringBuilder str = new StringBuilder();
        if (this.iterator().next() != null) {
            ActiviteRestreinte actRes = (ActiviteRestreinte) this.iterator().next();
            str.append("    P(ids, SEM_").append(numSemaphore).append(");\n");
            str.append("    transfert(GUICHET_").append(this.numEtape);
            if (actRes.estUneActivite()) {
                str.append(", ACTIVITE_" + actRes.numEtape).append(");\n");
            } else if (actRes.estUnGuichet()) {
                str.append(", GUICHET_" + actRes.numEtape).append(");\n");
            }
            str.append("    delai(MAX_DELAI, MIN_DELAI);\n");
            str.append("    V(ids, SEM_").append(numSemaphore).append(");\n");
        }
        return str.toString() + this.iterator().next().toC();
    }

    /**
     * Getter du nombre de jetons du guichet
     * @return un entier
     */
    public int getNbJetons(){
        return this.nbJetons;
    }
}