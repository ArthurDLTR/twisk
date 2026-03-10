package twisk.mondeIG;

import javafx.concurrent.Task;
import twisk.exceptions.MondeException;
import twisk.monde.*;
import twisk.outils.ClassLoaderPerso;
import twisk.outils.ThreadsManager;
import twisk.simulation.Client;
import twisk.simulation.Simulation;
import twisk.vues.Observateur;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;

public class SimulationIG implements Observateur {
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * Les correspondances entre les étapes du monde graphique et le modèle
     */
    private CorrespondancesEtapes corres;
    /**
     * Un objet pour l'introspection
     */
    private Object s;
    /**
     * Une méthode pour l'introspection
     */
    private Method ite;

    /**
     * Constructeur SimulationIG
     * @param m le monde graphique
     */
    public SimulationIG(MondeIG m){
        this.monde = m;
        s = null;
        this.ite = null;
    }

    /**
     * Crée le monde correspondant au mondeIG si c'est possible
     * @throws MondeException en cas de monde non valide pour pouvoir lancer une simulation
     */
    public void verifierMondeIG() throws MondeException{
        if (!this.monde.mondeValide()){
            //System.out.println("monde non valide");
            throw new MondeException("Le monde n'est pas valide");
        }
    }

    /**
     * Getter du mondeIg lié à la simulationIG
     * @return le mondeIG en attribut
     */
    public MondeIG getMonde() {
        return monde;
    }

    /**
     * Création du monde correspondant au monde graphique créé par l'utilisateur
     * @return le monde créé
     */
    private Monde creerMonde(){
        Monde monde = new Monde();

        CorrespondancesEtapes corres = new CorrespondancesEtapes();
        for(EtapeIG etapeIG : this.monde){
            if(etapeIG.estUneActivite()){
                ActiviteIG a = (ActiviteIG) etapeIG;
                if(!a.estRestreinte()){
                    corres.ajouter(a, new Activite(a.getNom(), a.getDelai(), a.getEcart()));
                } else {
                    corres.ajouter(a, new ActiviteRestreinte(a.getNom(), a.getDelai(), a.getEcart()));
                }
            } else {
                if (etapeIG.estUnGuichet()){
                    GuichetIG g = (GuichetIG) etapeIG;
                    corres.ajouter(g, new Guichet(g.getNom(), g.getNbJetons()));
                }
            }
        }

        for(EtapeIG etapeIG : this.monde){
            Etape etape = corres.get(etapeIG);
            for(EtapeIG succ : etapeIG.getSuccesseurs()){
                etape.ajouterSuccesseur(corres.get(succ));
            }

            monde.ajouter(etape);
            if(this.monde.getEntrees().contains(etapeIG)){
                monde.aCommeEntree(etape);
            }
            if(this.monde.getSorties().contains(etapeIG)){
                monde.aCommeSortie(etape);
            }
        }
        this.monde.setCorres(corres);
        return monde;

    }

    /**
     * Lance la simulation du monde créé à partir du monde graphique
     * @throws MondeException si le monde ne peut pas être simuler à partir du monde graphique
     */
    public void simuler() throws MondeException {
        verifierMondeIG();
        SimulationIG simulationIG = this;
        Task t = new Task<>() {
            @Override
            protected Object call() throws MondeException {
                // Initialisation du ClassLoader
                ClassLoaderPerso cl = new ClassLoaderPerso(monde.getClass().getClassLoader());
                Class<?> c;
                try {
                    c = cl.loadClass("twisk.simulation.Simulation");
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }

                // Vérification et création du monde avec SimuIG
                Monde mondeSimulation = creerMonde();
                Method m;
                monde.setSimuActive(true);
                // Initialisation de la simulation avec ClassLoader
                try {
                    s = c.newInstance();
                    setMethod(c.getMethod("iterator"));
                    m = c.getMethod("setNbClients", int.class);
                    m.invoke(s, monde.getNbClient());
                    m = c.getMethod("ajouterObservateur", Observateur.class);
                    m.invoke(s, simulationIG);
                    m = c.getMethod("simuler", mondeSimulation.getClass());
                    m.invoke(s, mondeSimulation);
                    m = null;
                } catch (InstantiationException e) {
                    throw new RuntimeException(e);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                } finally {
                    System.gc();
                    System.runFinalization();
                }

                cl = null;
                c = null;

                System.gc();
                System.runFinalization();

                monde.setSimuActive(false);
                monde.notifierObservateurs();
                return null;
            }
        };
        ThreadsManager.getInstance().lancer(t);
    }

    /**
     * Setter de la méthode d'introspection
     * @param m la nouvelle méthode
     */
    public void setMethod(Method m){
        ite = m;
    }

    /**
     * Fonction réagir pour vérifier que l'introspection pour les clients est faisable
     */
    @Override
    public void reagir() {
        if (s != null && ite != null) {
            try {
                monde.setClients((Iterator<Client>)ite.invoke(s));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
