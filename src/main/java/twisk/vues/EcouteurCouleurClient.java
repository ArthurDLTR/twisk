package twisk.vues;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import twisk.mondeIG.MondeIG;

import java.io.File;
import java.util.Optional;

public class EcouteurCouleurClient {
    /**
     * Le monde graphique
     */
    private MondeIG monde;

    /**
     * Constructeur de EcouteurCouleurClient
     * @param monde un monde graphique
     */
    public EcouteurCouleurClient(MondeIG monde) {
        this.monde = monde;
    }

    /**
     * Fonction de gestion de la couleur ou de l'image des clients
     */
    public void handle() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Sélectionner Couleur ou Image");
        alert.setHeaderText("Choisissez la couleur ou l'image de fond des clients");

        ColorPicker colorPicker = new ColorPicker();
        alert.getDialogPane().setContent(colorPicker);

        ButtonType buttonImage = new ButtonType("Image");
        ButtonType buttonColor = new ButtonType("Couleur");
        alert.getButtonTypes().setAll(buttonImage, buttonColor, ButtonType.CANCEL);

        Optional<ButtonType> response = alert.showAndWait();

        if (response.isPresent()) {
            if (response.get() == buttonColor) {
                Color color = colorPicker.getValue();
                monde.setClientColor(color);
            } else if (response.get() == buttonImage) {
                FileChooser fileChooser = new FileChooser();
                fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.gif")
                );
                File file = fileChooser.showOpenDialog(null);
                if (file != null) {
                    monde.setClientBackgroundImage(file.getPath());
                }
            }
            monde.notifierObservateurs();
        }
    }
}