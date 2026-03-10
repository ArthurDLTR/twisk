package twisk.monde;

import java.util.ArrayList;
import java.util.Iterator;

public class GestionnaireEtapes implements Iterable<Etape>{
    /**
     * Une arraylist pour stocker les étapes
     */
    private ArrayList<Etape> etapes;

    /**
     * Constructeur de GestionnaireEtapes
     */
    public GestionnaireEtapes(){
        this.etapes = new ArrayList<>();
    }

    /**
     * Fonction pour ajouter des Etape dans l'ArrayList etapes
     * @param etapes les Etape à stocker dans la collection etapes
     */
    public void ajouter(Etape ...etapes){
        for (Etape etape : etapes) {
            this.etapes.add(etape);
        }
    }

    /**
     * Getter de la taille de la collection etapes
     * @return un entier
     */
    public int nbEtapes(){
        return etapes.size();
    }

    /**
     * Itération des Etapes pour pouvoir parcourir la collection etapes
     * @return un itérateur d'Etape
     */
    @Override
    public Iterator<Etape> iterator() {
        return etapes.iterator();
    }

    /**
     * toString pour GestionnaireEtape
     * @return une chaîne de caractère
     */
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("Contenu du gestionnaire :\n");
        for (Etape e : this.etapes){
            str.append(e.toString()).append("\n");
        }
        return str.toString();
    }

    /**
     * Getter pour accéder à un élément de la collection etapes
     * @param i l'indice de l'élément auquel on voudrait accéder
     * @return une Etape
     */
    public Etape getEtape(int i){
        return this.etapes.get(i);
    }
}
