package com.example.demotchi;

import com.example.demotchi.dao.TypeCoursDAO;
import com.example.demotchi.model.TypeCours;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class TypeCoursController implements Initializable {
    // ... (Injections FXML) ...
    @FXML private TableView<TypeCours> typeCoursTable;
    @FXML private TableColumn<TypeCours, String> colType;
    @FXML private TableColumn<TypeCours, Double> colNbHeures;
    @FXML private TableColumn<TypeCours, Integer> colNbEnseignants;
    @FXML private TableColumn<TypeCours, Integer> colNbEtudiants;

    @FXML private ComboBox<String> typeComboBox;
    @FXML private TextField heuresField;
    @FXML private TextField enseignantsField;
    @FXML private TextField etudiantsField;

    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private Button btnReset;

    private TypeCoursDAO typeCoursDAO;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.typeCoursDAO = new TypeCoursDAO();

        colType.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colNbHeures.setCellValueFactory(new PropertyValueFactory<>("dureeParSeance"));
        colNbEnseignants.setCellValueFactory(new PropertyValueFactory<>("nbEnseignantsParGroupe"));
        colNbEtudiants.setCellValueFactory(new PropertyValueFactory<>("nbEtudiantsMax"));

        chargerTypesCours();

        btnAjouter.setOnAction(event -> ajouterTypeCoursAction());
        btnSupprimer.setOnAction(event -> supprimerTypeCoursAction());
        btnModifier.setOnAction(event -> modifierTypeCoursAction());
        btnReset.setOnAction(event -> reinitialiserChamps());

        typeCoursTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        typeComboBox.setValue(newSelection.getNom());
                        heuresField.setText(String.valueOf(newSelection.getDureeParSeance()));
                        enseignantsField.setText(String.valueOf(newSelection.getNbEnseignantsParGroupe()));
                        etudiantsField.setText(String.valueOf(newSelection.getNbEtudiantsMax()));
                    } else {
                        reinitialiserChamps();
                    }
                });
    }

    // --- LOGIQUE DES BOUTONS (try-catch présent) ---

    private void ajouterTypeCoursAction() {
        if (!validerChamps()) return;

        try {
            TypeCours nouveau = creerTypeCoursDepuisChamps(0);
            typeCoursDAO.ajouterTypeCours(nouveau);
            chargerTypesCours();
            afficherAlerte(Alert.AlertType.INFORMATION, "Succès", "Type de cours ajouté.");
            reinitialiserChamps();
        } catch (SQLException e) {
            afficherAlerte(Alert.AlertType.ERROR, "Erreur BD", "Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // ... (supprimerTypeCoursAction et modifierTypeCoursAction avec try-catch) ...

    private void supprimerTypeCoursAction() {
        TypeCours selectionne = typeCoursTable.getSelectionModel().getSelectedItem();
        if (selectionne == null) { /* ... */ return; }

        Optional<ButtonType> result = afficherConfirmation("Suppression", "Êtes-vous sûr de vouloir supprimer " + selectionne.getNom() + " ?");
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                typeCoursDAO.supprimerTypeCours(selectionne.getId());
                chargerTypesCours();
                afficherAlerte(Alert.AlertType.INFORMATION, "Succès", "Suppression effectuée.");
            } catch (SQLException e) {
                afficherAlerte(Alert.AlertType.ERROR, "Erreur BD", "Erreur lors de la suppression : " + e.getMessage());
            }
        }
    }

    private void modifierTypeCoursAction() {
        TypeCours selectionne = typeCoursTable.getSelectionModel().getSelectedItem();
        if (selectionne == null) { /* ... */ return; }
        if (!validerChamps()) return;

        try {
            TypeCours modifie = creerTypeCoursDepuisChamps(selectionne.getId());
            typeCoursDAO.modifierTypeCours(modifie);
            chargerTypesCours();
            afficherAlerte(Alert.AlertType.INFORMATION, "Succès", "Modification effectuée.");
        } catch (SQLException e) {
            afficherAlerte(Alert.AlertType.ERROR, "Erreur BD", "Erreur lors de la modification : " + e.getMessage());
        }
    }

    // --- UTILITIES (try-catch présent) ---
    private void chargerTypesCours() {
        try {
            typeCoursTable.getItems().setAll(typeCoursDAO.getAllTypeCours());
        } catch (SQLException e) {
            afficherAlerte(Alert.AlertType.ERROR, "Erreur de Connexion", "Impossible de charger les données : " + e.getMessage());
        }
    }

    // ... (Autres utilitaires) ...
    private void reinitialiserChamps() {
        typeComboBox.setValue(null);
        heuresField.clear();
        enseignantsField.clear();
        etudiantsField.clear();
    }
    private boolean validerChamps() { /* ... */ return true; }

    private TypeCours creerTypeCoursDepuisChamps(int id) {
        return new TypeCours(
                id,
                typeComboBox.getValue(),
                Integer.parseInt(etudiantsField.getText()),
                Integer.parseInt(enseignantsField.getText()),
                Double.parseDouble(heuresField.getText())
        );
    }
    private void afficherAlerte(Alert.AlertType type, String titre, String contenu) { /* ... */ }
    private Optional<ButtonType> afficherConfirmation(String titre, String contenu) { /* ... */ return Optional.empty(); }
}