package twisk.simulation;

import twisk.mondeIG.SujetObserve;
import twisk.outils.*;
import twisk.monde.*;

import java.util.Iterator;

public class Simulation extends SujetObserve implements Iterable<Client>{
    /**
     * Un entier qui est le nombre de clients dans la simulation
     */
    private int nbClients;
    /**
     * Gestionnaire des clients de la simulation
     */
    private GestionnaireClients gestionnaire;

    /**
     * Constructeur de Simulation
     */
    public Simulation(){
        this.gestionnaire = new GestionnaireClients();
    }

    /**
     * Fonction issue d'un fichier C pour démarrer la simulation du monde
     * @param nbEtapes un entier qui représente le nombre d'Etape du monde
     * @param nbGuichets un entier qui représente le nombre de Guichet du monde
     * @param nbClients un entier qui représente le nombre de Client
     * @param tabJetonsGuichet un tableau d'entier qui contienne le nombre de jetons de chaque guichet
     * @return un tableau d'entier
     */
    public native int[] start_simulation(int nbEtapes, int nbGuichets, int nbClients, int[] tabJetonsGuichet);

    /**
     * Fonction qui permet de savoir dans quelles etapes sont les clients
     * @param nbEtapes un entier qui est le nombre d'étapes du monde
     * @param nbClients un entier qui est le nombre de clients présents dans le monde
     * @return un tableau d'entier
     */
    public native int[] ou_sont_les_clients(int nbEtapes, int nbClients);

    /**
     * Fonction pour nettoyer le monde lorsque la simulation est terminée
     */
    public native void nettoyage();

    /**
     * Setter pour l'attribut nbClients
     * @param i un entier
     */
    public void setNbClients(int i){
        this.nbClients = i;
    }

    /**
     * Fonction qui permet la simulation du monde et l'affichage de l'état du monde sur la sortie standard
     * @param monde une classe Monde
     */
    public void simuler(Monde monde) {
        KitC kit = new KitC();
        String codeC = monde.toC();
        kit.creerEnvironnement();
        kit.creerFichier(codeC);
        kit.compiler();
        kit.construireLaBibliotheque();

        System.load("/tmp/twisk/libTwisk.so");

        int nbEtapes = monde.nbEtapes();
        int nbGuichets = monde.nbGuichets();
        int nbClients = this.nbClients;
        int[] tabJetonsGuichet = monde.tabJetons();

        //System.out.println(monde.toString());
        //System.out.println(codeC);

        int[] tabRetour=start_simulation(nbEtapes, nbGuichets, nbClients,  tabJetonsGuichet);
        //System.out.println("Le nombre d'étapes : " + nbEtapes + "\nLe nombre de guichets : " + nbGuichets + "\nLe nombre de clients : " + nbClients);
        int[] res = ou_sont_les_clients(nbEtapes, nbClients);

        // Affichage des numéros de processus des clients en début de simulation
        //System.out.print("Les clients : ");
        for (int i = 0; i < nbClients; i++){
            //System.out.print(" " + res[i+1]);
            // Ajout des processus clients dans le GestionnaireClients
            this.gestionnaire.setClients(res[i+1]);
        }
        //System.out.println();

        // Boucle d'affichage de l'état du monde à chaque mise à jour du monde
        while(res[nbClients + 1] != nbClients){
            notifierObservateurs();
            res = ou_sont_les_clients(nbEtapes, nbClients);
            // Affichage sur la sortie standard pour chaque étape sauf le sas de sortie
            for (int i = 0; i < nbEtapes; i++){
                if (i == 1){
                    if (nbEtapes != i+1){
                        i++;
                    } else {
                        break;
                    }

                }
                // On affiche sur la sortie standard le nom de l'étape et les clients qui y sont
                //System.out.print("Etape " + i + "(" + monde.getGestionnaire().getEtape(i).getNom() + ") " + res[nbClients * i + i] + " clients :");
                for (int j = 0; j < res[nbClients*i+i]; j++){
                    //System.out.print(" " + res[nbClients*i + i + j+1]);
                    // On met à jour les clients en envoyant l'étape dans laquelle ils se trouvent et leur rang dans la file d'attente de l'étape
                    this.gestionnaire.allerA(res[nbClients*i + i + j+1], monde.getGestionnaire().getEtape(i), j + 1);
                }
                //System.out.println();
            }
            // Affichage du sas de sortie (indice 1 du tableau res) sur la sortie standard
            //System.out.print("Sortie (" + monde.getGestionnaire().getEtape(1).getNom() + ") " + res[nbClients + 1] + " clients :");
            for (int i = 0; i < res[nbClients + 1]; i++){
                // On affiche chaque client du sas de sortie
                //System.out.print(" " + res[nbClients + i + 2]);
                // Mise à jour des clients qui sont dans la sortie
                this.gestionnaire.allerA(res[nbClients + i + 2], monde.getGestionnaire().getEtape(1), i + 1);
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.gc();
                System.runFinalization();
                nettoyage();
                gestionnaire.nettoyer();
                //e.printStackTrace();
            }
        }
        System.gc();
    }

    @Override
    public Iterator<Client> iterator() {
        return this.gestionnaire.iterator();
    }
}