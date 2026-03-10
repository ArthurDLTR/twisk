package twisk.vues;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import twisk.outilsIG.TailleComposants;
import twisk.mondeIG.*;
import twisk.simulation.Client;
import javafx.scene.paint.ImagePattern;

import java.io.File;
import java.util.Random;

public class VueActiviteIG extends VueEtapeIG {
    /**
     * La box pour l'affichage des clients
     */
    private Pane box;
    /**
     * Une instance de TailleComposants
     */
    private TailleComposants taille;

    /**
     * Constructeur de VueActiviteIG
     * @param monde le mondeIG
     * @param etape l'ActiviteIG qu'on souhaite afficher
     */
    public VueActiviteIG(MondeIG monde, EtapeIG etape){
        super(monde, etape);
        taille = this.taille.getInstance();
        this.label = new Label(this.etape.getNom() + ": " + etape.getDelai() + " ± " + etape.getEcart() + " temps");

        this.box = new Pane();

        // Initialisation de l'ombre pour la box
        DropShadow shadow = new DropShadow();
        shadow.setRadius(taille.getRadius());
        shadow.setOffsetX(8);
        shadow.setOffsetY(8);
        shadow.setColor(Color.DIMGRAY);

        ImageView imageView = new ImageView();

        HBox h = new HBox();
        h.getChildren().addAll(imageView,label);

        // Stylisation des éléments d'une activité
        this.label.setStyle("-fx-alignment: center");
        this.setPrefSize(this.taille.getLargeurAct(), this.taille.getHauteurAct());
        this.getChildren().addAll(h , this.box);

        if(this.monde.estUneEntree(this.etape) && this.monde.estUneSortie(this.etape)){
            this.setBorder(new Border(new BorderStroke(Color.YELLOW, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), BorderWidths.DEFAULT)));

            imageView = new ImageView(new Image("/images/EntreeSortie.png"));
            imageView.setFitHeight(23);
            imageView.setFitWidth(23);
            h.getChildren().set(0,imageView);
        }else if (this.monde.estUneEntree(this.etape)){
            this.setBorder(new Border(new BorderStroke(Color.YELLOW, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), BorderWidths.DEFAULT)));

            imageView = new ImageView(new Image("/images/entree.png"));
            imageView.setFitHeight(23);
            imageView.setFitWidth(23);
            h.getChildren().set(0,imageView);
        }else if (this.monde.estUneSortie(this.etape)){
            this.setBorder(new Border(new BorderStroke(Color.GREEN, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), BorderWidths.DEFAULT)));

            imageView = new ImageView(new Image("/images/sortie.png"));
            imageView.setFitHeight(23);
            imageView.setFitWidth(23);
            h.getChildren().set(0,imageView);
        }

        if (this.monde.isSelected(this.etape)) {
            this.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #73D2DE, #388697); -fx-background-radius: "+ taille.getRadius() +"px;");
            this.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, new CornerRadii(taille.getRadius()), new BorderWidths(3))));
        } else {
            this.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #84AFE6, #79BE88); -fx-background-radius: "+ taille.getRadius() +"px;");
        }


        this.box.setStyle("-fx-background-color: white; -fx-border-color: blue; -fx-border-radius: "+ taille.getRadius() +"px; -fx-background-radius: "+ taille.getRadius() +"px;");
        this.box.setMaxHeight(this.taille.getHauteurActBox());
        this.box.setMaxWidth(this.taille.getLargeurActBox());
        this.box.setMinHeight(this.taille.getHauteurActBox());
        this.box.setMinWidth(this.taille.getLargeurActBox());
        this.setEffect(shadow);
        this.setAlignment(Pos.TOP_CENTER);
        this.relocate(this.etape.getPosX(), this.etape.getPosY());
        reagir();
    }

    /**
     * Fonction reagir
     */

    public void reagir(){
        Runnable r = new Runnable() {
            @Override
            public void run() {
                box.getChildren().clear();
                if(monde.getSimuActive()){
                    TailleComposants taille = TailleComposants.getInstance();
                    int ecart = 10;
                    for(Client c : etape.getClients()) {
                        Circle cercle = new Circle(taille.getRayonClient());
                        String imagePath = monde.getClientBackgroundImage();
                        if (imagePath != null) {
                            Image image = new Image(new File(imagePath).toURI().toString());
                            ImagePattern imagePattern = new ImagePattern(image);
                            cercle.setFill(imagePattern);
                            cercle.setFill(imagePattern);
                        } else {
                            cercle.setFill(monde.getClientColor());
                        }
                        Random r = new Random();
                        int x = r.nextInt(taille.getLargeurActBox() - ecart) + ecart;
                        int y = r.nextInt(taille.getHauteurActBox() - ecart) + ecart;
                        cercle.setCenterX(x);
                        cercle.setCenterY(y);
                        box.getChildren().add(cercle);
                    }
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

