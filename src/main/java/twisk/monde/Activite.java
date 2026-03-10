package twisk.monde;

public class Activite extends Etape {
    /**
     * Un entier qui est le temps de délai des clients dans l'étape
     */
    protected int temps;
    /**
     * Un entier qui est l'écart possible en fonction du délai
     */
    protected int ecartTemps;

    /**
     * Constructeur de la Sous-Classe Activite
     * @param nom une chaîne de caractère qui contient le nom de l'activité
     */
    public Activite(String nom){
        super(nom);
        this.temps = 1;
        this.ecartTemps = 4;
    }

    /**
     * Constructeur de la Sous-Classe Activite
     * @param nom une chaîne de caractère contenant son nom
     * @param temps un entier qui représente le délai minimum de l'étape
     * @param ecartTemps un entier qui représente le délai maximum de l'étape en fonction de temps
     */
    public Activite(String nom, int temps, int ecartTemps){
        super(nom);
        this.temps = temps;
        this.ecartTemps = ecartTemps;
    }

    /**
     * Fonction estUneActivite
     * @return un booléen pour savoir s'il s'agit d'une activité
     */
    @Override
    public boolean estUneActivite(){
        return true;
    }

    /**
     * Fonction estUnGuichet
     * @return un booléen pour savoir s'il s'agit d'un guichet
     */
    @Override
    public boolean estUnGuichet(){
        return false;
    }

    /**
     * Fonction getTemps
     * @return un entier qui est la valeur de l'attribut temps
     */
    public int getTemps(){
        return temps;
    }

    /**
     * Fonction getEcartTemps
     * @return un entier qui est la valeur de l'attribut ecartTemps
     */
    public int getEcartTemps(){
        return ecartTemps;
    }

    /**
     * Fonction toString
     * @return une chaîne de caractère qui renseigne toutes les informations de l'Activite
     */
    public String toString() {
        return nom + " : " + gestionnaire.nbEtapes() + " successeur - ";
    }

    /**
     * Fonction toC
     * @return une chaîne de caractère qui adapte les informations de l'activité pour créer un code en C utilisable dans client.c
     */
    public String toC() {
        StringBuilder codeC = new StringBuilder();
        codeC.append("    delai(").append(temps + ecartTemps).append(", ").append(temps).append(");\n");
        if (nbSuccesseurs() > 1) {
            codeC.append("switch(rand() % " + gestionnaire.nbEtapes() + "){\n");
            int i = 0;
            for(Etape e : gestionnaire){
                codeC.append("case(" + i + "):\n");
                codeC.append("    transfert(ACTIVITE_").append(numEtape);
                if (iterator().next().estUneActivite()) {
                    codeC.append(", ACTIVITE_").append(e.numEtape).append(");\n");
                } else if (iterator().next().estUnGuichet()) {
                    codeC.append(", GUICHET_").append(e.numEtape).append(");\n");
                }
                codeC.append(e.toC() + "\n");
                codeC.append("break;\n");
                i++;
            }
            codeC.append("}\n");
        } else {
            codeC.append("    transfert(ACTIVITE_").append(numEtape);
            if (iterator().next().estUneActivite()) {
                codeC.append(", ACTIVITE_").append(iterator().next().numEtape).append(");\n");
            } else if (iterator().next().estUnGuichet()) {
                codeC.append(", GUICHET_").append(iterator().next().numEtape).append(");\n");
            }
            codeC.append(this.iterator().next().toC());
        }
        return codeC.toString();
    }

}