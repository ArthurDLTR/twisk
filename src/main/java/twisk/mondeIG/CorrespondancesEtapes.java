package twisk.mondeIG;

import twisk.monde.Etape;

import java.util.ArrayList;
import java.util.HashMap;

public class CorrespondancesEtapes {
    /**
     * Une HashMap qui stocke les etapes avec pour clé leur équivalent dans le monde graphique
     */
    private HashMap<EtapeIG, Etape> etapes;

    /**
     * Constructeur de CorrespondancesEtapes
     */
    public CorrespondancesEtapes(){
        etapes = new HashMap<EtapeIG, Etape>();
    }

    /**
     * Fonction pour ajouter une etape
     * @param etapeIG l'etape graphique
     * @param etape l'étape correspondante à l'étape graphique
     */
    public void ajouter(EtapeIG etapeIG, Etape etape){
        etapes.put(etapeIG, etape);
    }

    /**
     * Getter d'un élément de la HashMap
     * @param etapeIG une étape graphique qui est la clé dans la HashMap
     * @return Une étape qui correspond à l'étape graphique passée en paramètre
     */
    public Etape get(EtapeIG etapeIG){
        return etapes.get(etapeIG);
    }
}
