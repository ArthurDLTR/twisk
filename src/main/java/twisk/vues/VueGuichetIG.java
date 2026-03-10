package twisk.vues;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.outilsIG.TailleComposants;
import twisk.simulation.Client;

import java.util.ArrayList;
import java.util.Random;

public class VueGuichetIG extends VueEtapeIG {
    /**
     * La box contenant les cases pour les clients
     */
    private HBox box;
    /**
     * Une instance de TAilleComposants
     */
    private TailleComposants taille;
    /**
     * Une liste des cases du guichet
     */
    private ArrayList<Pane> cases;

    /**
     * Constructeur de VueGuichetIG
     * @param monde le mondeIG
     * @param etape l'Etape affichée par la vue
     */
    public VueGuichetIG(MondeIG monde, EtapeIG etape){
        super(monde, etape);
        taille = this.taille.getInstance();
        this.label = new Label(this.etape.getNom() + ": " + etape.getNbJetons() + " jetons");
        this.box = new HBox();
        this.cases = new ArrayList<Pane>();
        for (int i = 0; i < 10; i++) {
            this.cases.add(new Pane());
        }
        // Ombre du guichet
        DropShadow shadow = new DropShadow();
        shadow.setRadius(taille.getRadius());
        shadow.setOffsetX(8);
        shadow.setOffsetY(8);
        shadow.setColor(Color.DIMGRAY);
        // Initialisation pour l'image pour désigner que le guichet est une entrée
        ImageView imageView = new ImageView();
        HBox h = new HBox();
        h.getChildren().addAll(imageView,label);


        // Stylisation des éléments du guichet
        this.label.setStyle("-fx-alignment: center");
        this.setPrefSize(this.taille.getLargeurGui(), this.taille.getHauteurGui());
        this.getChildren().addAll(h);
        this.box.getChildren().addAll(cases);

        for(int i = 0; i < this.cases.size(); i++){
            this.cases.get(i).setMinSize(this.taille.getLargeurGuiCase(), this.taille.getHauteurGuiCase());
            this.cases.get(i).setStyle("-fx-background-color: white; -fx-border-color: green; -fx-background-radius: 5px; -fx-border-radius: 5px;");
        }

        if(this.monde.estUneEntree(this.etape)){
            this.setBorder(new Border(new BorderStroke(Color.YELLOW, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), BorderWidths.DEFAULT)));
            imageView = new ImageView(new Image("/images/entree.png"));
            imageView.setFitHeight(23);
            imageView.setFitWidth(23);
            h.getChildren().set(0,imageView);
        }

        this.getChildren().addAll(this.label, this.box);
        if(this.monde.isSelected(this.etape)){
            this.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #457E78, #C1EC7A); -fx-background-radius: "+ taille.getRadius() +"px;");
            this.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), new BorderWidths(3))));
        } else {
            this.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #ec4830, #41EC7A); -fx-background-radius: "+ taille.getRadius() +"px;");
        }
        this.box.setMinSize(this.taille.getLargeurGuiBox(), this.taille.getHauteurGuiBox());
        this.setEffect(shadow);
        this.setAlignment(Pos.TOP_CENTER);
        this.relocate(this.etape.getPosX(), this.etape.getPosY());
        reagir();
    }

    /**
     * Fonction réagir
     */
    @Override
    public void reagir() {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                if (monde.getSimuActive()) {
                    TailleComposants taille = TailleComposants.getInstance();
                    for (Client c : etape.getClients()) {
                        if(c.getRang() <= 10) {
                            Circle cercle = new Circle(taille.getRayonClient());
                            String imagePath = monde.getClientBackgroundImage();
                            if (imagePath != null) {
                                ImagePattern ip = new ImagePattern(new Image(imagePath));
                                cercle.setFill(ip);
                            } else {
                                cercle.setFill(monde.getClientColor());
                            }
                            cercle.setCenterX(taille.getLargeurGuiCase() / 2);
                            cercle.setCenterY(taille.getHauteurGuiCase() / 2);
                            if(etape.getSensCirculation()) {
                                cases.get(10 - (c.getRang())).getChildren().add(cercle);
                            } else {
                                cases.get(c.getRang() - 1).getChildren().add(cercle);
                            }
                        }
                    }
                }
            }
        };
        if (Platform.isFxApplicationThread()) {
            r.run();
        } else {
            Platform.runLater(r);
        }
    }
}
