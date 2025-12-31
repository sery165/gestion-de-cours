package com.example.demotchi;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class NavbarController {

    @FXML private TableView<?> tableAffectations;
    @FXML private TableColumn<?, String> colAnneeUniversitaire;
    @FXML private TableColumn<?, String> colUE;
    @FXML private TableColumn<?, String> colEnseignant;
    @FXML private TableColumn<?, String> colTypeCours;
    @FXML private TableColumn<?, String> colIDLibelle;
    @FXML private TableColumn<?, String> colRestants;

    @FXML
    public void initialize() {
        // Comme Affectation a été supprimé, il n'y a plus de modèle.
        // Les colonnes sont laissées vides volontairement.

        // Aucun ajout de données ici
        // tableAffectations.getItems().addAll(...);
    }
}
