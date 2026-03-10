package twisk.mondeIG;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import twisk.exceptions.MondeException;
import twisk.exceptions.TwiskException;
import twisk.monde.ActiviteRestreinte;
import twisk.monde.Etape;
import twisk.outils.*;
import twisk.outilsIG.*;
import twisk.simulation.Client;
import twisk.vues.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MondeIG extends SujetObserve implements Iterable<EtapeIG> {
    /**
     * HashMap d'étapes avec des clés qui sont des chaînes de caractère
     */
    private HashMap<String, EtapeIG> etapes;
    /**
     * Une liste d'arc
     */
    private ArrayList<ArcIG> arcs;
    /**
     * Une instance de FabriqueIdentifiant
     */
    private FabriqueIdentifiant fab;
    /**
     * Une instance de TailleComposants
     */
    private TailleComposants taille;
    /**
     * Un point de contrôle
     */
    private PointDeControleIG pdc;
    /**
     * Une liste d'étapes qui sont les étapes sélectionnées
     */
    private ArrayList<EtapeIG> etapesSelected;
    /**
     * Une liste d'arc qui sont les arcs sélectionnés par l'utilisateur
     */
    private ArrayList<ArcIG> arcsSelected;
    /**
     * Une liste d'étapes qui sont les entrées du monde
     */
    private ArrayList<EtapeIG> entrees;
    /**
     * Une liste d'étapes qui sont les sorties du monde
     */
    private ArrayList<EtapeIG> sorties;
    /**
     * Une instance de CorrespondancesEtapes
     */
    private CorrespondancesEtapes corres;
    /**
     * Un booléen qui représente si la simulation est en cours
     */
    private boolean simuActive;
    /**
     * Un entier qui est le nombre de client
     */
    private int nbClient;
    /**
     * Une couleur pour les clients
     */
    private Color clientColor;
    /**
     * Une chaîne de caractère pour mettre une image en fond des clients
     */
    private String clientBackgroundImage;


    /**
     * Getter de l'HashMap contenant toutes les Etape du monde graphique
     * @return une HashMap de chaîne de caractères et d'EtapeIG
     */
    public HashMap<String, EtapeIG> getEtapes() {
        return etapes;
    }

    /**
     * Constructeur du MondeIG
     */
    public MondeIG(){
        // Initialisation des différentes collections
        this.etapes = new HashMap<String, EtapeIG>();
        this.arcs = new ArrayList<ArcIG>();
        this.etapesSelected = new ArrayList<EtapeIG>();
        this.arcsSelected = new ArrayList<ArcIG>();
        this.entrees = new ArrayList<EtapeIG>();
        this.sorties = new ArrayList<EtapeIG>();
        this.simuActive = false;
        // Instances des singletons
        fab = this.fab.getInstance();
        taille = this.taille.getInstance();
        // Initialisation des autres variables
        nbClient = 5;
        // Initialisation d'une première activité visible au lancement du main
        this.ajouter("Activite");

        // Initialisation  couleur client de base
        this.clientColor = Color.BLACK;


    }

    /**
     * Getter de l'ArrayList contenant les arcs du monde graphique
     * @return une ArrayList d'ArcIG
     */
    public ArrayList<ArcIG> getArcs() {
        return this.arcs;
    }

    /**
     * Fonction pour renommer l'EtapeIG sélectionnée
     * @param s le nouveau nom de l'EtapeIG
     * @throws TwiskException exception si plusieurs EtapeIG sont sélectionnées
     */
    public void renommer(String s) throws TwiskException {
        if (this.etapesSelected.size() == 1){
            this.etapesSelected.get(0).setNom(s);
        } else {
            throw new TwiskException("Erreur de renommage");
        }
    }

    /**
     * Modification du délai d'une EtapeIG
     * @param i l'entier représentant le nouveau délai
     * @throws TwiskException si plusieurs EtapeIG sont sélectionnées
     */
    public void modifDelai(int i) throws TwiskException{
        if (this.etapesSelected.size() == 1){
            if (this.etapesSelected.get(0).getEcart() < i && i > 0){
                this.etapesSelected.get(0).setEcart(i);
            }else {
                throw new TwiskException("Erreur lors de la saisie du délai");
            }
        } else {
            throw new TwiskException("Erreur lors de la saisie du délai");
        }

    }

    /**
     * Modification de l'écart d'une EtapeIG
     * @param i l'entier représentant le nouvel écart
     * @throws TwiskException si plusieurs EtapeIG sont sélectionnées
     */
    public void modifEcart(int i) throws TwiskException{
        if (this.etapesSelected.size() == 1){
            if (this.etapesSelected.get(0).getDelai() > i && i >= 0){
                this.etapesSelected.get(0).setEcart(i);
            }else {
                throw new TwiskException("Erreur lors de la saisie du délai");
            }
        } else {
            throw new TwiskException("Erreur lors de la saisie de l'écart");
        }
    }

    /**
     * Gestion des PointDeControleIG lors de la tentative de création d'ArcIG entre deux d'entre eux
     * @param p le PointDeControleIG sur lequel l'utilisateur a cliqué
     * @throws TwiskException si l'ArcIG ne remplit pas les conditions pour être créé
     */
    public void setPdc(PointDeControleIG p) throws TwiskException{
        if (this.pdc == null) {
            this.pdc = p;
        } else {
            if(arcValide(this.pdc, p)) {
                this.ajouter(this.pdc, p);
                this.pdc = null;
            } else {
                this.pdc = null;
                throw new TwiskException("Erreur d'arc");
            }
        }
    }

    /**
     * Création de l'itérateur pour la HashMap etapes
     * @return un Iterator d'EtapeIG
     */
    @Override
    public Iterator<EtapeIG> iterator(){
        return this.etapes.values().iterator();
    }

    /**
     * Fonction d'ajout d'une EtapeIG dans le mondeIG
     * @param type le type d'EtapeIG que l'on souhaite ajouter au mondeIG
     */
    public void ajouter(String type){
        if (type.equals("Activite")){
            //System.out.println("Ajout d'une activité");
            String id = this.fab.getIdentifiantEtape();
            ActiviteIG act = new ActiviteIG("" + this.etapes.size(), this.taille.getLargeurAct(), this.taille.getHauteurAct());
            act.setIdentifiant(id);
            etapes.put(id, act);
            notifierObservateurs();
        } else if (type.equals("Guichet")) {
            //System.out.println("Ajout d'un guichet");
            String id = this.fab.getIdentifiantEtape();
            GuichetIG gui = new GuichetIG("" + this.etapes.size(), this.taille.getLargeurGui(), this.taille.getHauteurGui());
            gui.setIdentifiant(id);
            etapes.put(id, gui);
            notifierObservateurs();
        }
    }



    /**
     * Fonction d'ajout d'ArcIG
     * @param p1 le départ de l'ArcIG
     * @param p2 l'arrivée de l'ArcIG
     */
    public void ajouter(PointDeControleIG p1, PointDeControleIG p2){
        if(!estAccessibleDepuis(p1.getEtape(), p2.getEtape())){
            if(p1.equals(p1.getEtape().getPoint(0))){
                p1.getEtape().setSensCirculation(false);
            } else {
                p1.getEtape().setSensCirculation(true);
            }
            arcs.add(new ArcIG(p1, p2));
            p1.getEtape().addSuccesseur(p2.getEtape());
            p2.getEtape().addPredecesseur(p1.getEtape());
            notifierObservateurs();
        }
    }

    /**
     * Fonction de vérification d'accéssibilité
     * @param candidat L'étape pour laquelle on veut vérifier l'accessibilité.
     * @param racine L'étape racine à partir de laquelle on démarre la recherche.
     * @return un booléen selon si l'étape est accessible ou non
     */
    public boolean estAccessibleDepuis(EtapeIG candidat, EtapeIG racine) {
        if (racine.equals(candidat)) {
            return true;
        }
        for (EtapeIG successeur : racine.getSuccesseurs()) {
            if (estAccessibleDepuis(candidat, successeur)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Fonction de vérification des conditions de création d'un ArcIG
     * @param p1 le point de départ de l'ArcIG
     * @param p2 le point d'arrivée de l'ArcIG
     * @return un booléen selon si l'ArcIG est valide ou non
     */
    public Boolean arcValide(PointDeControleIG p1, PointDeControleIG p2){
        return !p1.getEtape().getNom().equals(p2.getEtape().getNom());
    }

    /**
     * Ajout des EtapeIG dans une Arraylist pour savoir lesquelles sont sélectionnées par l'utilisateur
     * @param e l'EtapeIG sélectionnée  par l'utilisateur
     */
    public void addSelected(EtapeIG e){
        this.etapesSelected.add(e);
        notifierObservateurs();
    }

    /**
     * Ajout d'un ArcIG dans une ArrayList pour savoir lesquels sont sléectionnés
     * @param a l'ArcIG sélectionné par l'utilisateur
     */
    public void addSelected(ArcIG a){
        this.arcsSelected.add(a);
        notifierObservateurs();
    }

    /**
     * Retrait des EtapeIG de l'ArrayList de sélection
     * @param e l'Etape désélectionnée par l'utilisateur
     */
    public void removeSelected(EtapeIG e){
        for(int i = 0; i < this.etapesSelected.size(); i++){
            if (e.equals(this.etapesSelected.get(i))){
                this.etapesSelected.remove(this.etapesSelected.get(i));
                break;
            }
        }
        notifierObservateurs();
    }

    /**
     * Retrait de la sélection d'un ArgIG
     * @param a l'ArcIG désélectionné par l'utilisateur
     */
    public void removeSelected(ArcIG a){
        for(int i = 0; i < this.arcsSelected.size(); i++){
            if(a.equals(this.arcsSelected.get(i))){
                this.arcsSelected.remove(this.arcsSelected.get(i));
                a.getDepart().getEtape().removeSuccesseur(a.getArrivee().getEtape());
                a.getArrivee().getEtape().removePredecesseur(a.getDepart().getEtape());
                break;
            }
        }
        notifierObservateurs();
    }

    /**
     * Fonction pour retirer la sélection sur toutes les EtapeIG
     */
    public void removeAllSelected(){
        this.getEtapesSelected().removeAll(this.getEtapesSelected());
        notifierObservateurs();
    }

    /**
     * Fonction pour retirer la sélection sur tous les ArcIG
     */
    public void removeAllArcSelected(){
        this.getArcsSelected().removeAll(this.getArcsSelected());
        notifierObservateurs();
    }

    /**
     * Getter de l'ArrayList de toutes les EtapeIG sélectionnées
     * @return une ArrayList d'EtapeIG
     */
    public ArrayList<EtapeIG> getEtapesSelected(){
        return this.etapesSelected;
    }

    /**
     * Getter des ArcIG sélectionnées
     * @return une ArrayList d'ArcIG
     */
    public ArrayList<ArcIG> getArcsSelected(){
        return this.arcsSelected;
    }

    /**
     * Permet de savoir si l'Etape a été sélectionnée par l'utilisateur
     * @param e une EtapeIG
     * @return un booléen selon si l'EtapeIG est sléectionnée ou non
     */
    public Boolean isSelected (EtapeIG e){
        for(EtapeIG etape : this.getEtapesSelected()){
            if (e.equals(etape)){
                return true;
            }
        }
        return false;
    }

    /**
     * Permet de savoir si l'ArcIG est sélectionné
     * @param a un ArcIG
     * @return un booléen
     */
    public Boolean isSelected (ArcIG a){
        for (ArcIG arc : this.getArcsSelected()){
            if (a.equals(arc)){
                return true;
            }
        }
        return false;
    }

    /**
     * Supprime tous les ArcIG sélectionnés par l'utilisateur
     */
    public void deleteSelected(){
        for (int i = 0; i < this.arcsSelected.size(); i++){
            this.arcs.remove(this.arcsSelected.get(i));
        }
        for(int i = 0; i < this.etapesSelected.size(); i++){
            for(int y = 0; y < this.arcs.size(); y++){
                if (this.arcs.get(y).getDepart().getEtape().equals(this.etapesSelected.get(i)) || this.arcs.get(y).getArrivee().getEtape().equals(this.etapesSelected.get(i))){
                    this.arcs.remove(this.arcs.get(y));
                }
            }
            this.etapes.remove(this.etapesSelected.get(i).getIdentifiant());
        }
        notifierObservateurs();
    }

    /**
     * Déplace une EtapeIG
     * @param e l'EtapeIG que l'on souhaite déplacer
     * @param x la nouvelle coordonnée verticale
     * @param y la nouvelle coordonnée horizontale
     */
    public void moveEtape(EtapeIG e, int x, int y){
        for (EtapeIG etape : this){
            if( e.equals(etape)) {
                e.setPosX(x);
                e.setPosY(y);
                e.deplacerPoints();
            }
        }
    }

    /**
     * Getter de l'ArrayList des entrées du mondeIG
     * @return une ArrayList d'EtapeIG
     */
    public ArrayList<EtapeIG> getEntrees(){
        return this.entrees;
    }

    /**
     * Getter de l'ArrayList des sorties du mondeIG
     * @return une ArrayList d'EtapeIG
     */
    public ArrayList<EtapeIG> getSorties(){
        return this.sorties;
    }

    /**
     * Permet de savoir si une EtapeIG est une entrée
     * @param e une EtapeIG
     * @return un booléen
     */
    public Boolean estUneEntree(EtapeIG e){
        for(int i = 0; i < this.entrees.size(); i++){
            if (e.equals(this.entrees.get(i))){
                return true;
            }
        }
        return false;
    }

    /**
     * Permet de savoir si une EtapeIG est une sortie
     * @param e une EtapeIG
     * @return un booléen
     */
    public Boolean estUneSortie(EtapeIG e){
        for(int i = 0; i < this.sorties.size(); i++){
            if (e.equals(this.sorties.get(i))){
                return true;
            }
        }
        return false;
    }

    /**
     * Ajout une EtapeIG comme entrée
     * @param e une EtapeIG que l'on veut ajouter comme entrée
     */
    public void addEntree(EtapeIG e){
        this.entrees.add(e);
        notifierObservateurs();
    }

    /**
     * Ajout d'une EtapeIG comme sortie
     * @param e une EtapeIG
     */
    public void addSortie(EtapeIG e){
        if(e.estUneActivite()){
            this.sorties.add(e);
            notifierObservateurs();
        }
    }

    /**
     * Retrait d'une EtapeIG comme entrée
     * @param e une EtapeIG
     */
    public void removeEntree(EtapeIG e){
        for(int i = 0; i < this.entrees.size(); i++){
            if (e.equals(this.entrees.get(i))){
                this.entrees.remove(e);
            }
        }
    }

    /**
     * Retrait d'une EtapeIG en tant que sortie
     * @param e une EtapeIG
     */
    public void removeSortie(EtapeIG e){
        for(int i = 0; i < this.sorties.size(); i++){
            if (e.equals(this.sorties.get(i))){
                this.sorties.remove(e);
            }
        }
    }

    /**
     * Modification du nombre de jetons d'une EtapeIG
     * @param x le nouveau nombre de jetons
     * @throws TwiskException si plusieurs EtapeIG sont sélectionnées
     */
    public void modifNbJetons(int x) throws TwiskException {
        if (this.etapesSelected.size() == 1){
            if (this.etapesSelected.get(0).estUnGuichet() && x > 0){
                this.etapesSelected.get(0).setNbJetons(x);
            }else {
                throw new TwiskException("Erreur lors de la modification du nombre de jetons");
            }
        } else {
            throw new TwiskException("Erreur lors de la modification du nombre de jetons");
        }
    }

    /**
     * Vérifie si le monde est valide pour pouvoir lancer une simulation
     * @return un booléen selon si le monde est valide
     * @throws MondeException si les conditions ne sont pas remplies pour pouvoir lancer la simulation
     *
     */
    public boolean mondeValide() throws MondeException {
        if(this.entrees.isEmpty() || this.sorties.isEmpty()){
            throw new MondeException("Le monde que l'on souhaite créer n'est pas valide");
        }
        for (EtapeIG sortie : this.sorties) {
            boolean estAtteinte = false;
            for (EtapeIG entree : this.entrees) {
                if (estAccessibleDepuis(sortie, entree)) {
                    estAtteinte = true;
                    break;
                }
            }
            if (!estAtteinte) {
                throw new MondeException("La sortie " + sortie.getNom() + " n'est pas atteignable depuis une entrée.");
            }
        }
        for (EtapeIG etape : this.etapes.values()) {
            if (etape.estUnGuichet() && etape.getSuccesseurs().size() != 1) {
                throw new MondeException("Le guichet " + etape.getNom() + " doit avoir exactement un successeur.");
            }
        }
        return true;
    }

    /**
     * Setter du CorrespondancesEtapes du monde
     * @param c une instance de CorrespondancesEtapes
     */
    public void setCorres(CorrespondancesEtapes c){
        corres = c;
    }

    /**
     * Getter de l'état de la simulation
     * @return true si la simulation est en cours
     */
    public boolean getSimuActive(){
        return this.simuActive;
    }

    /**
     * Setter de l'état de la simulation
     * @param b un booléen qui est le nouvel état de la simulation
     */
    public void setSimuActive(Boolean b){
        this.simuActive = b;
    }

    /**
     * Getter du nombre de client du monde
     * @return un entier qui est le nombre de client
     */
    public int getNbClient(){
        return nbClient;
    }

    /**
     * Setter du nombre de client
     * @param x un entier qui le nouveau nombre de client
     * @throws TwiskException si le nombre de client n'est pas valable
     */
    public void setNbClient(int x) throws TwiskException{
        if(x>0 && x < 50) {
            nbClient = x;
        } else {
            throw new TwiskException("Mauvais nombre de clients");
        }
    }

    /**
     * Setter des clients
     * @param it une liste iterable des clients à ajouter dans le monde
     */
    public void setClients(Iterator<Client> it){
        for(EtapeIG e : this){
            e.clearClients();
        }
        while(it.hasNext()){
            Client c = it.next();
            for (EtapeIG e : this){
                if(corres.get(e).equals(c.getEtape())){
                    e.ajouterClient(c);
                }
            }
        }
        notifierObservateurs();
    }

    /**
     * Setter de la couleur du client
     * @param color la nouvelle couleur du client
     */
    public void setClientColor(Color color) {
        this.clientColor = color;
        this.clientBackgroundImage = null;
    }

    /**
     * Getter de la couleur des clients
     * @return la couleur des clients
     */
    public Color getClientColor() {
        return this.clientColor;
    }

    /**
     * Setter de l'image des clients
     * @param path le chemin absolu vers l'image
     */
    public void setClientBackgroundImage(String path) {
        this.clientBackgroundImage = path;
        this.clientColor = null; // Clear color if background image is set
    }

    /**
     * Getter du chemin absolu de l'image
     * @return une chaîne de caractère qui est le chemin absolu
     */
    public String getClientBackgroundImage() {
        return this.clientBackgroundImage;
    }
}