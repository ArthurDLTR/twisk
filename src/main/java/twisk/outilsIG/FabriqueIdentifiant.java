package twisk.outilsIG;

public class FabriqueIdentifiant{
    /**
     * Un entier qui est le nombre d'étape
     */
    private static int noEtape;
    /**
     * Une instance du singleton
     */
    private static FabriqueIdentifiant instance;
    /**
     * Instanciation en singleton de la classe FabriqueIdentifiant
     * @return une instance de FabriqueIdentifiant
     */
    public static FabriqueIdentifiant getInstance(){
        if(instance==null){
            instance = new FabriqueIdentifiant();
            noEtape = 0;
        }
        return instance;
    }

    /**
     * Getter d'identifiant d'Etape
     * @return un entier
     */
    public String getIdentifiantEtape(){
        this.noEtape++;
        return "Etape" + this.noEtape;
    }
}