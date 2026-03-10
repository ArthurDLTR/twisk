package twisk.monde;

public class SasEntree extends Activite {
    /**
     * Constructeur de la Sous-Classe SasEntree
     */
    public SasEntree(){
        super("Entrée");
    }

    /**
     * Fonction toString
     * @return une chaîne de caractère contenant les informations du SasEntree
     */
    public String toString() {
        return "entrée : " + gestionnaire.nbEtapes() + " successeur - ";
    }

    /**
     * Fonction toC
     * @return une chaîne de caractère qui adapte les informations du SasEntree pour créer un code en C utilisable dans client.c
     */
    @Override
    public String toC(){
        StringBuilder str = new StringBuilder();
        str.append("    entrer(ACTIVITE_").append(numEtape).append(");\n");
        str.append("    delai(MAX_DELAI, MIN_DELAI);\n");
        if (this.nbSuccesseurs() > 1) {
            // A corriger car il faut un for each avec chaque successeur pour simuler les différents mondes créés au lieu d'en choisir un seul
            str.append("switch(rand() % " + gestionnaire.nbEtapes() + "){\n");
            int i = 0;
            for(Etape e : gestionnaire){
                str.append("case(" + i + "):\n");
                str.append("    transfert(ACTIVITE_").append(this.numEtape);
                if (this.iterator().next().estUneActivite()) {
                    str.append(", ACTIVITE_").append(this.iterator().next().numEtape).append(");\n");
                } else if (this.iterator().next().estUnGuichet()) {
                    str.append(", GUICHET_").append(this.iterator().next().numEtape).append(");\n");
                }
                str.append(e.toC() + "\n");
                str.append("break;\n");
                i++;
            }
            str.append("}\n");
        } else {
            str.append("    transfert(ACTIVITE_").append(this.numEtape);
            if (this.iterator().next().estUneActivite()) {
                str.append(", ACTIVITE_").append(this.iterator().next().numEtape).append(");\n");
            } else if (this.iterator().next().estUnGuichet()) {
                str.append(", GUICHET_").append(this.iterator().next().numEtape).append(");\n");
            }
            str.append(this.iterator().next().toC());

        }

        return str.toString();
    }

    /**
     * Fonction estUneActivite
     * @return un booléen pour savoir s'il s'agit d'une activité
     */
    @Override
    public boolean estUneActivite() {
        return true;
    }
}