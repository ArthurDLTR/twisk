package twisk.outils;

import javafx.concurrent.Task;

import java.util.ArrayList;

public class ThreadsManager {
    /**
     * Une liste des threads
     */
    private ArrayList<Thread> threads;
    /**
     * Instance pour le singleton
     */
    private static ThreadsManager instance;
    /**
     * Instanciation en singleton de la classe ThreadsManager
     * @return une instance de ThreadsManager s'il n'en existe pas
     */
    public static ThreadsManager getInstance(){
        if (instance == null){
            instance = new ThreadsManager();
        }
        return instance;
    }

    /**
     * Constructuer de ThreadsManager
     */
    private ThreadsManager(){
        threads = new ArrayList<Thread>();
    }

    /**
     * Lance un thread stocké
     * @param task une tâche à exécuter
     */
    public void lancer(Task task){
        Thread t = new Thread(task);
        t.start();
        threads.add(t);
    }

    /**
     * Supprime tous les threads
     */
    public void detruireTout(){
        for(Thread t : threads){
            t.interrupt();
        }
    }
}
