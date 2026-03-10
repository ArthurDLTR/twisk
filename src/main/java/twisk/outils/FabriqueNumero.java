package twisk.outils;

public class FabriqueNumero {
    /**
     * Un singleton de FabriqueNumero
     */
    private static FabriqueNumero instance;
    /**
     * Un entier qui est un compteur d'étape
     */
    private int cptEtape;
    /**
     * Un entier qui est un compteur de sémaphore
     */
    private int cptSemaphore;

    /**
     * Instanciation en singleton de la classe FabriqueNumero
     * @return une instance de FabriqueNumero si elle n'a pas encore été crée
     */
    public static FabriqueNumero getInstance(){
        if(instance == null){
            instance =new FabriqueNumero();
        }
        return instance;
    }

    /**
     * Constructeur de FabriqueNumero
     */
    private FabriqueNumero(){
        cptSemaphore=1;
        cptEtape =0;
    }

    /**
     * Fonction pour réinitialiser FabriqueNumero
     */
    public void reset(){
        cptEtape=0;
        cptSemaphore=1;
    }

    //GETTER

    /**
     * Getter d'un numero unique pour un identifiant d'Etape
     * @return un entier
     */
    public int getNumeroEtape(){
        int nombreEtapes=cptEtape;
        cptEtape++;
        return nombreEtapes;
    }

    /**
     * Getter des identifiants pour les numeros de Semaphore
     * @return un entier
     */
    public int getNumeroSemaphore(){
        int nombreSema = cptSemaphore;
        cptSemaphore++;
        return nombreSema;
    }


}
