package twisk.simulation;

import javafx.scene.paint.Color;
import twisk.monde.Etape;

public class Client {
    /**
     * une etape où se trouve le client
     */
    private Etape etape;
    /**
     * Un entier qui représente le rang du client
     */
    private int rang;
    /**
     * une entier qui est le numéro de processus du client
     */
    private int numeroClient;
    /**
     * La couleur du client
     */
    private Color couleur;
    /**
     * Une chaîne de caractère qui est le chemin absolue de l'image
     */
    private String imageFond;

    /**
     * Constructeur de Client
     * @param numero le numéro unique associé au client
     */
    public Client(int numero){
        this.numeroClient = numero;
    }

    /**
     * Getter du rang du client
     * @return un entier qui est le rang du client
     */
    public int getRang() {
        return rang;
    }

    /**
     * Met à jour les attributs rang et etape du client
     * @param etape l'étape où se trouve le client
     * @param rang le rang du client dans la file d'attente
     */
    public void allerA(Etape etape, int rang){
        this.etape = etape;
        this.rang = rang;
    }

    public Etape getEtape() {
        return etape;
    }

    /**
     * Getter de l'attribut numeroClient
     * @return un entier qui est le numéro du client
     */
    public int getNumero(){
        return this.numeroClient;
    }

    /**
     * Getter pour la couleur du client
     * @return la couleur du client
     */
    public Color getCouleur() {
        return couleur;
    }

    /**
     * Setter pour la couleur du client
     * @param couleur la nouvelle couleur du client
     */
    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }

    /**
     * Getter pour l'image de fond du client
     * @return le chemin de l'image de fond du client
     */
    public String getImageFond() {
        return imageFond;
    }

    /**
     * Setter pour l'image de fond du client
     * @param imageFond le chemin de la nouvelle image de fond du client
     */
    public void setImageFond(String imageFond) {
        this.imageFond = imageFond;
    }
}
