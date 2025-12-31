package com.example.demotchi;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.event.ActionEvent;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    // --- 1. Tous vos boutons sont ici ---
    @FXML private Button btnAttribus;
    @FXML private Button btnCours;
    @FXML private Button btnEnseignants;
    @FXML private Button btnTypesCours;
    @FXML private Button btnUE;
    @FXML private Button btnChargeMaxEnseignant;

    @FXML private StackPane centerContentArea;

    // --- 2. Initialisation (Liaison de TOUS les boutons) ---
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // On lie chaque bouton à la même méthode handleButtonClick
        btnAttribus.setOnAction(this::handleButtonClick);
        btnCours.setOnAction(this::handleButtonClick);
        btnEnseignants.setOnAction(this::handleButtonClick);
        btnTypesCours.setOnAction(this::handleButtonClick);
        btnUE.setOnAction(this::handleButtonClick);
        btnChargeMaxEnseignant.setOnAction(this::handleButtonClick);
    }

    // --- 3. Gestionnaire d'Événements Dynamique ---
    private void handleButtonClick(ActionEvent event) {
        Button sourceButton = (Button) event.getSource();

        // On récupère le texte du bouton (ex: "ATTRIBUS")
        String viewName = sourceButton.getText();

        System.out.println("Clic sur le bouton : " + viewName);

        // On transforme le texte en nom de fichier (ex: "attribus.fxml")
        String fxmlFilename = viewName.toLowerCase().replace(" ", "") + ".fxml";

        chargerPageDynamique(fxmlFilename);
    }

    // --- 4. Logique de Chargement de Vue ---
    private void chargerPageDynamique(String fxmlFilename) {
        try {
            // IMPORTANT : On ajoute le chemin complet vers vos ressources
            String fullPath = "/com/example/demotchi/" + fxmlFilename;

            System.out.println("Tentative de chargement : " + fullPath);

            URL resourceUrl = getClass().getResource(fullPath);

            if (resourceUrl == null) {
                System.err.println("❌ ERREUR : Fichier introuvable -> " + fullPath);
                return;
            }

            // Chargement du fichier FXML
            FXMLLoader loader = new FXMLLoader(resourceUrl);
            Node content = loader.load();

            // Mise à jour de l'affichage central
            if (centerContentArea != null) {
                centerContentArea.getChildren().clear();
                centerContentArea.getChildren().add(content);
                System.out.println("✅ Succès : " + fxmlFilename + " est affiché.");
            }

        } catch (IOException e) {
            System.err.println("❌ ÉCHEC du chargement de : " + fxmlFilename);
            e.printStackTrace();
        }
    }
}