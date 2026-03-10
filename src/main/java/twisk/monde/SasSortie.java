package twisk.monde;

public class SasSortie extends Activite{

    /**
     * Constructeur de la sous-classe SasSortie
     */
    public SasSortie(){
        super("SasSortie");
    }

    /**
     * Fonction toString
     * @return une chaîne de caractère contenant les informations du SasSortie
     */
    public String toString() {
        return "sortie : " + gestionnaire.nbEtapes() + " successeur - ";
    }

    /**
     * Fonction toC
     * @return une chaîne de caractère contenant du code C pour pouvoir être utilisé dans le fichier client.c
     */
    public String toC() {
        return "";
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