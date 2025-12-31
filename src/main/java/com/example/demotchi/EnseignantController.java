package com.example.demotchi;

import com.example.demotchi.dao.EnseignantDAO;
import com.example.demotchi.model.Enseignant;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory; // INDISPENSABLE
import javafx.event.ActionEvent;

import java.sql.SQLException;
import java.util.List;

public class EnseignantController {

    @FXML private TableView<Enseignant> enseignantsTable;
    @FXML private TableColumn<Enseignant, String> colNom;
    @FXML private TableColumn<Enseignant, String> colPrenom;
    @FXML private TableColumn<Enseignant, String> colGrade;
    @FXML private TableColumn<Enseignant, String> colStatut;

    @FXML private TextField nomField, prenomField, emailField;
    @FXML private ComboBox<String> gradeComboBox, statutComboBox;
    @FXML private Label lblTotalEnseignants;

    private final ObservableList<Enseignant> listeEnseignants = FXCollections.observableArrayList();
    private EnseignantDAO enseignantDAO = new EnseignantDAO();

    @FXML
    public void initialize() {
        // --- ÉTAPE 1 : LIER LES COLONNES AUX ATTRIBUTS DU MODÈLE ---
        // Les noms entre guillemets doivent correspondre EXACTEMENT aux noms des variables
        // dans votre classe Enseignant (nom, prenom, grade, statut)
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colGrade.setCellValueFactory(new PropertyValueFactory<>("grade"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // Lier la liste à la table
        enseignantsTable.setItems(listeEnseignants);

        // Charger les données existantes
        refreshTable();

        // Mettre à jour le compteur
        listeEnseignants.addListener((javafx.collections.ListChangeListener<Enseignant>) c -> {
            lblTotalEnseignants.setText(String.valueOf(listeEnseignants.size()));
        });
    }

    private void refreshTable() {
        try {
            List<Enseignant> enseignants = enseignantDAO.getAllEnseignants();
            listeEnseignants.setAll(enseignants);
            lblTotalEnseignants.setText(String.valueOf(listeEnseignants.size()));
            enseignantsTable.refresh(); // Force le rafraîchissement visuel
        } catch (SQLException e) {
            showError("Erreur de chargement BDD : " + e.getMessage());
        }
    }

    @FXML
    private void handleAjouter(ActionEvent event) {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String grade = gradeComboBox.getValue();
        String statut = statutComboBox.getValue();
        String email = emailField.getText().trim();

        if (nom.isEmpty() || prenom.isEmpty() || grade == null || statut == null) {
            showError("Veuillez remplir tous les champs obligatoires !");
            return;
        }

        try {
            // Création de l'objet (ID 0 car auto-incrémenté en BDD)
            Enseignant nouvelEnseignant = new Enseignant(0, nom, prenom, grade, statut, email);

            // Enregistrement réel
            enseignantDAO.addEnseignant(nouvelEnseignant);

            // Recharger pour voir l'ID réel et la nouvelle ligne
            refreshTable();
            handleReset(null);

            // Notification de succès
            Alert success = new Alert(Alert.AlertType.INFORMATION);
            success.setContentText("Enseignant ajouté avec succès !");
            success.show();

        } catch (SQLException e) {
            showError("Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @FXML
    private void handleSupprimer(ActionEvent event) {
        Enseignant selected = enseignantsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                enseignantDAO.deleteEnseignant(selected.getId());
                refreshTable();
            } catch (SQLException e) {
                showError("Erreur de suppression : " + e.getMessage());
            }
        } else {
            showError("Veuillez sélectionner une ligne dans le tableau.");
        }
    }
    @FXML
    private void handleModifier(ActionEvent event) {
        Enseignant selected = enseignantsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                // Récupération des valeurs saisies dans les champs
                String nom = nomField.getText().trim();
                String prenom = prenomField.getText().trim();
                String grade = gradeComboBox.getValue();
                String statut = statutComboBox.getValue();
                String email = emailField.getText().trim();

                if (nom.isEmpty() || prenom.isEmpty()) {
                    showError("Le nom et le prénom sont obligatoires.");
                    return;
                }

                // Mise à jour de l'objet sélectionné
                selected.setNom(nom);
                selected.setPrenom(prenom);
                selected.setGrade(grade);
                selected.setStatut(statut);
                selected.setEmail(email);

                // 1. Sauvegarde dans la base de données
                enseignantDAO.updateEnseignant(selected);

                // 2. Rafraîchissement de l'interface
                refreshTable();
                handleReset(null);

                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.setTitle("Succès");
                success.setHeaderText(null);
                success.setContentText("Enseignant modifié avec succès !");
                success.show();

            } catch (SQLException e) {
                showError("Erreur lors de la modification en base de données : " + e.getMessage());
            }
        } else {
            showError("Veuillez sélectionner un enseignant dans le tableau pour le modifier.");
        }
    }

    @FXML
    private void handleReset(ActionEvent event) {
        nomField.clear();
        prenomField.clear();
        emailField.clear();
        gradeComboBox.getSelectionModel().clearSelection();
        statutComboBox.getSelectionModel().clearSelection();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}