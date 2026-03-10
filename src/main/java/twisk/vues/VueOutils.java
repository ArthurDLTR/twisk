package twisk.vues;

import com.sun.glass.ui.PlatformFactory;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.layout.TilePane;
import twisk.mondeIG.*;
import javafx.scene.image.ImageView;

import javax.tools.Tool;
import java.util.ArrayList;
import javafx.geometry.Insets;

public class VueOutils extends TilePane implements Observateur {
    /**
     * Le monde graphique
     */
    private MondeIG monde;
    /**
     * Une liste de boutons
     */
    private ArrayList<Button> boutons;
    /**
     * Une imageview pour le logo de lancement de simulation
     */
    private ImageView iv;

    /**
     * Constructeur VueOutils
     * @param monde le mondeIG
     */
    public VueOutils(MondeIG monde){
        this.boutons = new ArrayList<Button>();
        this.monde = monde;
        monde.ajouterObservateur(this);
        Button btnAct = new Button("Activité +");
        Button btnGui = new Button("Guichet +");
        Button btnSimu = new Button("");
        this.boutons.add(btnAct);
        this.boutons.add(btnGui);
        this.boutons.add(btnSimu);

        iv = new ImageView();
        if(this.monde.getSimuActive()){
            iv.setImage(new Image("/images/stop.png"));
        } else {
            iv.setImage(new Image("/images/fleche.png"));
        }
        iv.setFitHeight(btnSimu.getHeight());
        iv.setFitWidth(btnSimu.getWidth());
        btnSimu.setGraphic(iv);


        btnAct.setTooltip(new Tooltip("Ajouter une activité"));
        btnGui.setTooltip(new Tooltip("Ajouter un guichet"));
        btnSimu.setTooltip(new Tooltip("Lancer la simulation"));

        // Code Css pour le style bouton
        String buttonStyle = "-fx-background-radius: 50%; " +
                "-fx-min-width: 90px; " +
                "-fx-min-height: 90px; " +
                "-fx-max-width: 90px; " +
                "-fx-max-height: 60px; " +
                "-fx-background-color: #28a745; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: white;";

        btnAct.setStyle(buttonStyle.replace("#28a745", "green"));
        btnGui.setStyle(buttonStyle.replace("#28a745", "blue"));
        btnSimu.setStyle(buttonStyle.replace("#28a745", "red"));


        btnAct.setOnAction(new EcouteurBoutonActivite(this.monde));
        btnGui.setOnAction(new EcouteurBoutonGuichet(this.monde));
        btnSimu.setOnAction(new EcouteurSimulation(new SimulationIG(this.monde)));


        this.setHgap(20);
        this.setVgap(20);
        this.setPadding(new Insets(20, 20, 20, 20));

        this.getChildren().addAll(btnAct, btnGui, btnSimu);
    }

    /**
     * Fonction de réaction qui permet d'ajouter une activité
     */
    @Override
    public void reagir(){
        Runnable r = new Runnable() {
            @Override
            public void run() {
                if(monde.getSimuActive()){
                    iv.setImage(new Image("/images/stop.png"));
                } else {
                    iv.setImage(new Image("/images/fleche.png"));
                }
            }
        };

        if(Platform.isFxApplicationThread()){
            r.run();
        } else {
            Platform.runLater(r);
        }
    }
}