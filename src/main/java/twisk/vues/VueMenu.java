package twisk.vues;

import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.input.KeyCombination;
import twisk.mondeIG.MondeIG;
import twisk.outils.ThreadsManager;

public class VueMenu extends MenuBar implements Observateur{
    /**
     * Un menu pour contenir la possibilité de fermer l'application
     */
    private Menu fic;
    /**
     * Un menuItem pour quitter l'application
     */
    private MenuItem quit;
    /**
     * Un menu pour éditer les composants du monde
     */
    private Menu edit;
    /**
     * Un menuItem pour supprimer des étapes ou des arcs
     */
    private MenuItem suppr;
    /**
     * Un menuItem pour renommer une étape
     */
    private MenuItem renommer;
    /**
     * Un menuItem pour supprimer les éléments sélectionnés
     */
    private MenuItem supprSelec;
    /**
     * Un menuItem pour modifier le nombre de clients du monde
     */
    private MenuItem nbClients;
    /**
     * Un menu pour définir les composants du monde
     */
    private Menu monde;
    /**
     * Un MenuItem pour définir les étapes en entrées
     */
    private MenuItem entree;
    /**
     * Un MenuItem pour définir les étapes comme sortie
     */
    private MenuItem sortie;
    /**
     * Un menu pour modifier les paramètres des étapes
     */
    private Menu param;
    /**
     * Un menuItem pour modifier le délai d'une étape
     */
    private MenuItem delai;
    /**
     * Un menuItem pour modifier l'écart d'une étapee
     */
    private MenuItem ecart;
    /**
     * Un menuItem pour modifier le nombre de jetons d'un guichet
     */
    private MenuItem jetons;
    /**
     * Un menuItem pour modifier l'apparence des clients
     */
    private MenuItem ClientAppearance;

    /**
     * Constructeur de VueMenu
     * @param m le mondeIG
     */
    public VueMenu(MondeIG m){
        m.ajouterObservateur(this);
        this.quit = new MenuItem("Quitter");
        this.quit.setOnAction(e -> {
            ThreadsManager.getInstance().detruireTout();
            Platform.exit();
        });

        this.suppr = new MenuItem("Supprimer");
        this.suppr.setOnAction(new EcouteurSupprimer(m));
        this.renommer = new MenuItem("Renommer la séléction");
        this.renommer.setOnAction(new EcouteurRenommer(m));
        this.supprSelec = new MenuItem("Effacer la sélection");
        this.supprSelec.setOnAction(new EcouteurEffacer(m));
        this.nbClients = new MenuItem("Changer le nombre de client du monde");
        this.nbClients.setOnAction(new EcouteurNbClient(m));

        this.entree = new MenuItem("Entrée");
        this.entree.setAccelerator(KeyCombination.keyCombination("Ctrl+E"));
        this.entree.setOnAction(new EcouteurEntree(m));
        this.sortie = new MenuItem("Sortie");
        this.sortie.setAccelerator(KeyCombination.keyCombination("Ctrl+S"));
        this.sortie.setOnAction(new EcouteurSortie(m));

        this.delai = new MenuItem("Délai");
        this.delai.setOnAction(new EcouteurDelai(m));
        this.ecart = new MenuItem("Ecart");
        this.ecart.setOnAction(new EcouteurEcart(m));
        this.jetons = new MenuItem("Changer le nombre de jetons du guichet");
        this.jetons.setOnAction(new EcouteurJetons(m));

        this.ClientAppearance = new MenuItem("Changer l'apparence des clients");
        this.ClientAppearance.setOnAction(e -> new EcouteurCouleurClient(m).handle());

        this.monde = new Menu("Monde");
        this.fic = new Menu("Fichier");
        this.edit = new Menu("Edition");
        this.param = new Menu("Paramètres");

        this.fic.getItems().add(quit);
        this.edit.getItems().addAll(suppr, renommer, supprSelec, nbClients,ClientAppearance);
        this.monde.getItems().addAll(entree, sortie);
        this.param.getItems().addAll(delai, ecart, jetons);
        this.getMenus().addAll(fic, edit, monde, param);


        String marronGlace = "-fx-background-color: #8f655c; -fx-text-fill: black;";
        this.setStyle(marronGlace);


        String menuStyle = "-fx-background-color: #cd9388; -fx-text-fill: black; -fx-border-color: black; -fx-border-width: 1px;";

        this.fic.setStyle(menuStyle);
        this.edit.setStyle(menuStyle);
        this.monde.setStyle(menuStyle);
        this.param.setStyle(menuStyle);




    }

    /**
     * Fonction réagir
     */
    @Override
    public void reagir() {

    }
}
