package twisk.vues;

public interface Observateur {
    /**
     * Fonction abstraite déclinée dans chaque écouteur du monde graphique
     */
    public abstract void reagir();
}