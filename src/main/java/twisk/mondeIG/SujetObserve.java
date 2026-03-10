package twisk.mondeIG;

import twisk.vues.Observateur;

import java.util.ArrayList;
import java.util.Iterator;

public class SujetObserve {
    /**
     * Liste des observateurs du monde graphique
     */
    private ArrayList<Observateur> obs;

    /**
     * Constructeur de SujetObserve
     */
    public SujetObserve() {
        this.obs = new ArrayList<Observateur>();
    }

    /**
     * Ajout d'observateur
     * @param v l'observateur a ajouté
     */
    public void ajouterObservateur(Observateur v){
        this.obs.add(v);
    };

    /**
     * Fonction pour mettre à jour l'affichage graphique
     */
    public void notifierObservateurs(){
        for(int i = 0; i < this.obs.size(); i++){
            obs.get(i).reagir();
        }
    }
}