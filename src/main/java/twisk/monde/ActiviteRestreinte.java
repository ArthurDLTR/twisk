package twisk.monde;

public class ActiviteRestreinte extends Activite{
    /**
     * Constructeur ActiviteRestreinte
     * @param nom une chaîne de caractère
     */
    public ActiviteRestreinte(String nom) {
        super(nom);
    }

    /**
     * Constructeur ActiviteRestreinte
     * @param nom une chaîne de caractère
     * @param temps un entier
     * @param ecartTemps un entier
     */
    public ActiviteRestreinte(String nom, int temps, int ecartTemps) {
        super(nom, temps, ecartTemps);
    }

    /**
     * Donnes les informations de l'ActiviteRestreinte
     * @return une chaîne de caractère
     */
    public String toString() {
        return nom + " : " + temps + " temps, " + ecartTemps + " ecart temps";
    }
}