package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.util.Iterator;


public class Monde implements Iterable<Etape>{
    /**
     * Un gestionnaireEtapes qui est le gestionnaire des etapes du monde
     */
    private GestionnaireEtapes gestionnaire;
    /**
     * Un sasSortie qui est la sortie du monde
     */
    private SasSortie sortie;
    /**
     * Un SasEntree qui est l'entrée du monde
     */
    private SasEntree entree;

    /**
     * Constructeur de la classe Monde
     */
    public Monde() {
        gestionnaire = new GestionnaireEtapes();
        FabriqueNumero.getInstance().reset();
        entree = new SasEntree();
        sortie = new SasSortie();
        gestionnaire.ajouter(entree, sortie);
    }

    /**
     * Fonction pour définir les activités qui servent d'entrées au monde
     * @param etapes les étapes qui sont les entrées du monde
     */
    public void aCommeEntree(Etape... etapes) {
        this.entree.ajouterSuccesseur(etapes);
    }

    /**
     * Fonction pour définir les sorties du monde
     * @param etapes les étapes qui sont les sorties du monde
     */
    public void aCommeSortie(Etape... etapes) {
        for (Etape e : etapes){
            e.ajouterSuccesseur(sortie);
        }
    }

    /**
     * Fonction pour ajouter des étapes dans la collection gestionnaire du monde
     * @param etapes les Etape a ajouté
     */
    public void ajouter(Etape... etapes) {
        for (Etape etape : etapes) {
            gestionnaire.ajouter(etape);
        }
    }

    /**
     * Getter du nombre d'éléments dans la collection gestionnaire
     * @return un entier
     */
    public int nbEtapes() {
        return gestionnaire.nbEtapes();
    }

    /**
     * Getter du nombre de Guichet dans la collection gestionnaire
     * @return un entier
     */
    public int nbGuichets() {
        int cpt = 0;
        for (Etape etape : gestionnaire) {
            // A changer car pas le droit d'utiliser instanceof
            if (etape.estUnGuichet()) {
                cpt++;
            }
        }
        return cpt;
    }

    /**
     * Tableau qui récupère le nombre de jetons de chaque guichet
     * @return
     */
    public int[] tabJetons(){
        int[] tab = new int[nbGuichets()];
        int i = 0;
        for(Etape e : this.gestionnaire){
            if(e.estUnGuichet()){
                Guichet g = (Guichet) e;
                tab[i] = g.getNbJetons();
                i++;
            }
        }
        return tab;
    }

    /**
     * Itération de la collection gestionnaire du monde
     * @return un itérateur
     */
    public Iterator<Etape> iterator() {
        return gestionnaire.iterator();
    }

    /**
     * Génère le code en C nécessaire pour l'en-tête du fichier client.c
     * @return une chaîne de caractère
     */
    public String enTete(){
        return "#include <stdlib.h>\n#include <stdio.h>\n#include \"def.h\"\n#include \"time.h\"\n#include <unistd.h>\n";
    }

    /**
     * Génère les constantes pour client.c en fonction des etapes stockées dans la collection gestionnaire
     * @return une chaîne de caractère
     */
    public String constantes(){
    StringBuilder str = new StringBuilder();
        int cpt = 0;
        // GENERATION DES CONSTANTES DES ETAPES
        for (Etape e : gestionnaire) {
            str.append("#define ");
            if (e.estUneActivite()) {
                str.append("ACTIVITE_").append(e.getNumEtape());
            } else if (e.estUnGuichet()) {
                str.append("GUICHET_").append(e.getNumEtape());
            }
            str.append(" ").append(cpt).append("\n");
            cpt++;
        }

        // LES DIFFERENTS DELAIS
        str.append("\n#define MAX_DELAI 5\n#define MIN_DELAI 1\n");
        //System.out.println(nbGuichets());
        // GENERATION DES SEMAPHORES
        for(int i = 0; i < nbGuichets(); i++) {
            str.append("\n#define SEM_").append(i+1).append(" ").append(i+1);
        }

        return str.toString() + "\n";
    }

    /**
     * Fonction récursive qui génère le corps de la fonction main du fichier client.c
     * @return une chaîne de caractère
     */
    public String toC() {
        StringBuilder codeC = new StringBuilder();
        // Génération des includes
        codeC.append(this.enTete());
        // Génération des constantes
        codeC.append(this.constantes());
        //ENTREE
        codeC.append("\nvoid simulation(int ids){\nint nb = time(NULL)^getpid();\nsrand(nb);\n");
        codeC.append(entree.toC());
        codeC.append("}\n");

        return codeC.toString();
    }

    /**
     * Getter pour le gestionnaire du monde
     * @return un GestionnaireEtapes
     */
    public GestionnaireEtapes getGestionnaire() {
        return gestionnaire;
    }

    /**
     * Fonction toString du monde
     * @return uen chaîne de caractère
     */
    public String toString(){
        StringBuilder str = new StringBuilder();
        str.append("Contenu du monde :\n");
        str.append(this.entree.toString());
        str.append("\n");
        str.append(this.sortie.toString());
        str.append("\n");
        for (Etape e : this.gestionnaire){
            str.append(e.toString()).append("\n");
        }
        return str.toString();
    }

}

