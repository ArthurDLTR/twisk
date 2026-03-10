package twisk.mondeIG;

import twisk.simulation.Client;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public abstract class EtapeIG implements Iterable<PointDeControleIG>{
    /**
     * Une chaîne de caractère qui est le nom de l'étape
     */
    protected String nom;
    /**
     * Une chaîne de caractère qui est l'identifiant de l'étape
     */
    protected String identifiant;
    /**
     * Un entier qui est la position de l'étape sur l'axe x
     */
    protected int posX;
    /**
     * Un entier qui est la position de l'étape sur l'axe y
     */
    protected int posY;
    /**
     * Un entier qui est la largeur de l'étape
     */
    protected int largeur;
    /**
     * Un entier qui est la hauteur de l'étape
     */
    protected int hauteur;
    /**
     * Un Random pour générer des nombres aléatoires
     */
    protected Random rand;
    /**
     * Un entier qui est le délai de l'étape
     */
    protected int delai;
    /**
     * Un entier qui est l'écart possible en fonction du délai
     */
    protected int ecart;
    /**
     * Une ArrayList qui contient les points de l'Etape
     */
    protected ArrayList<PointDeControleIG> points;
    /**
     * Une ArrayList qui contient les clients présents dans l'étape
     */
    protected ArrayList<Client> clients;
    /**
     * Un booléen pour les guichets pour savoir dans quelle direction les clients doivent sortir du guichet (true : droite, false : gauche)
     */
    protected boolean sensCirculation;
    /**
     * Une ArrayList d'EtapeIG qui sont les successeurs de cette étape
     */
    protected ArrayList<EtapeIG> successeurs;
    /**
     * Une ArrayList d'EtapeIG qui sont les prédecesseurs de cette étape
     */
    protected ArrayList<EtapeIG> predecesseurs;

    /**
     * Constructeur d'EtapeIG
     * @param nom une chaîne de caractère qui est le nom de l'étape
     * @param larg un entier qui est la largeur de l'étape
     * @param haut un entier qui est la hauteur de l'étape
     */
    public EtapeIG(String nom, int larg, int haut){
        this.nom = nom;
        this.largeur = larg;
        this.hauteur = haut;
        this.rand = new Random();
        this.posX = rand.nextInt(500 - larg);
        this.posY = rand.nextInt(500 - haut);
        delai = 4;
        ecart = 1;
        this.points = new ArrayList<PointDeControleIG>();
        this.placerPoints();
        clients = new ArrayList<>();
        successeurs = new ArrayList<>();
        predecesseurs = new ArrayList<>();
    }

    /**
     * Getter de la position x de l'étape
     * @return un entier qui est sa position sur l'axe x
     */
    public int getPosX(){
        return this.posX;
    }

    /**
     * Setter de la position x de l'étape
     * @param x un entier qui est la nouvelle position sur l'axe x de l'étape
     */
    public void setPosX(int x) {
        this.posX = x;
    }

    /**
     * Getter de la position y de l'étape
     * @return un entier qui est la position sur l'axe y de l'étape
     */
    public int getPosY(){
        return this.posY;
    }

    /**
     * Setter de la position y de l'étape
     * @param y un entier qui est la nouvelle position sur l'axe y de l'étape
     */
    public void setPosY(int y){
        this.posY = y;
    }

    /**
     * Getter de la largeur de l'étape
     * @return une entier qui est la largeur
     */
    public int getLargeur(){
        return this.largeur;
    }

    /**
     * Getter de la hauteur de l'étape
     * @return un entier qui est la hauteur
     */
    public int getHauteur(){
        return this.hauteur;
    }

    /**
     * Getter du nom de l'étape
     * @return une chaîne de caractère qui est le nom de l'étape
     */
    public String getNom(){return this.nom;}

    /**
     * Getter de l'identifiant de l'étape
     * @return une chaîne de caractère qui est l'identifiant de l'étape
     */
    public String getIdentifiant(){
        return this.identifiant;
    }

    /**
     * Setter de l'identifiant de l'étape
     * @param str une chaîne de caractère qui est le nouvel identifiant de l'étape
     */
    public void setIdentifiant(String str){
        this.identifiant = str;
    }

    /**
     * Setter du nom de l'étape
     * @param str une chaîne de caractère qui est le nouveau nom de l'étape
     */
    public void setNom(String str){
        this.nom = str;
    }

    /**
     * Getter du délai de l'étape
     * @return un entier qui est le délai
     */
    public int getDelai(){
        return this.delai;
    }

    /**
     * Setter du délai de l'étape
     * @param delai un entier qui est le nouveau délai
     */
    public void setDelai(int delai) {
        this.delai = delai;
    }

    /**
     * Getter de l'écart de l'étape
     * @return
     */
    public int getEcart(){
        return this.ecart;
    }

    /**
     * Setter de l'écart de l'étape
     * @param ecart un entier qui est le nouvel écart de l'étape
     */
    public void setEcart(int ecart){
        this.ecart = ecart;
    }

    /**
     * Itérateur des PointDeControle de l'étape
     * @return un Iterator
     */
    @Override
    public Iterator<PointDeControleIG> iterator(){
        return this.points.iterator();
    }

    /**
     * Fonction qui place les points de l'étape
     */
    public void placerPoints(){
        this.points.removeAll(this.points);
        if(this.estUnGuichet()){
            this.points.add(new PointDeControleIG(this, "1", this.posX, this.posY + this.hauteur/2));
            this.points.add(new PointDeControleIG(this, "1", this.posX + this.largeur, this.posY + this.hauteur/2));
        }else{
            this.points.add(new PointDeControleIG(this, "1", this.posX + this.largeur/2, this.posY));
            this.points.add(new PointDeControleIG(this, "1", this.posX, this.posY + this.hauteur/2));
            this.points.add(new PointDeControleIG(this, "1", this.posX + this.largeur/2, this.posY + this.hauteur));
            this.points.add(new PointDeControleIG(this, "1", this.posX + this.largeur, this.posY + this.hauteur/2));
        }
    }

    /**
     * Fonction pour replacer les points de l'étape quand elle est déplacée
     */
    public void deplacerPoints(){
        if(this.estUnGuichet()){
            this.points.get(0).setPosX(this.posX);
            this.points.get(0).setPosY(this.posY + this.hauteur/2);
            this.points.get(1).setPosX(this.posX + this.largeur);
            this.points.get(1).setPosY(this.posY + this.hauteur/2);
        }else{
            this.points.get(0).setPosX(this.posX + this.largeur/2);
            this.points.get(0).setPosY(this.posY);
            this.points.get(1).setPosX(this.posX);
            this.points.get(1).setPosY(this.posY + this.hauteur/2);
            this.points.get(2).setPosX(this.posX + this.largeur/2);
            this.points.get(2).setPosY(this.posY + this.hauteur);
            this.points.get(3).setPosX(this.posX + this.largeur);
            this.points.get(3).setPosY(this.posY + this.hauteur/2);
        }

    }

    /**
     * Getter pour savoir si une étape est une activité
     * @return un booléan, vrai si l'étape est une activité
     */
    public Boolean estUneActivite(){return false;};

    /**
     * Getter pour savoir si une étape est un guichet
     * @return un booléen, vrai si l'étape est un guichet
     */
    public Boolean estUnGuichet(){return false;};

    /**
     * Setter du nombre de jetons du guichet
     * @param x le nouveau nombre de jetons
     */
    public abstract void setNbJetons(int x);

    /**
     * Getter du nombre de jetons du guichet
     * @return un entier qui est le nombre de jetons
     */
    public abstract int getNbJetons();

    /**
     * Ajout de successeurs à l'étape
     * @param s une EtapeIG qui est un successeur de l'étape
     */
    public void addSuccesseur(EtapeIG s) {
        if (!successeurs.contains(s)) {
            successeurs.add(s);
        }
    }

    /**
     * Retrait d'un successeur
     * @param s une EtapeIG qui doit être retiré des successeurs
     */
    public void removeSuccesseur(EtapeIG s) {
        if (successeurs.contains(s)) {
            successeurs.remove(s);
        }
    }

    /**
     * Ajout de predecesseurs de l'étape
     * @param p une Etape qui doit être ajouter aux predecesseurs
     */
    public void addPredecesseur(EtapeIG p) {
        if (!predecesseurs.contains(p)) {
            predecesseurs.add(p);
        }
    }

    /**
     * Retrait d'un predecesseur
     * @param p une Etape qui doit être retiré des prédecesseurs
     */
    public void removePredecesseur(EtapeIG p) {
        if (predecesseurs.contains(p)) {
            predecesseurs.remove(p);
        }
    }

    /**
     * Getter des successeurs de l'étape
     * @return une liste des successeurs
     */
    public ArrayList<EtapeIG> getSuccesseurs() {
        return successeurs;
    }

    /**
     * Getter des prédecesseurs de l'étape
     * @return une liste des prédecesseurs
     */
    public ArrayList<EtapeIG> getPredecesseurs() {
        return predecesseurs;
    }

    /**
     * Getter des clients de l'étape
     * @return une liste des clients présents dans l'étape
     */
    public ArrayList<Client> getClients(){
        return clients;
    }

    /**
     * Fonction pour nettoyer les clients présents dans l'étape
     */
    public void clearClients(){
        clients.clear();
    }

    /**
     * Ajout d'un client dans l'étape
     * @param c
     */
    public void ajouterClient(Client c){
        clients.add(c);
    }

    /**
     * Getter du sens de circulation dans le guichet
     * @return un booléen qui représente le sens de circulation de l'étape
     */
    public boolean getSensCirculation() {
        return sensCirculation;
    }

    /**
     * Setter du sens de circulation du guicher
     * @param sensCirculation un booléen représentant le nouveau sens de circulation du guichet
     */
    public void setSensCirculation(boolean sensCirculation){
        this.sensCirculation = sensCirculation;
    }

    /**
     * Getter d'un point de controle de l'étape
     * @param i l'indice du point
     * @return un PointDeControle
     */
    public PointDeControleIG getPoint(int i){
        return points.get(i);
    }
}