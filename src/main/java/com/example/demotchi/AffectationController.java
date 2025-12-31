package com.example.demotchi;

import com.example.demotchi.dao.AffectationDAO;
import com.example.demotchi.dao.CoursDAO;
import com.example.demotchi.dao.EnseignantDAO;
import com.example.demotchi.model.Affectation;
import com.example.demotchi.model.Cours;
import com.example.demotchi.model.Enseignant;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class AffectationController implements Initializable {

    // --- Injections FXML ---
    @FXML private ComboBox<Enseignant> enseignantCombo;
    @FXML private ComboBox<Cours> coursCombo;
    @FXML private TextField heuresField;
    @FXML private Label reliquatLabel;
    @FXML private Button btnValider;

    // --- DAOs ---
    private AffectationDAO dao = new AffectationDAO();
    private EnseignantDAO ensDao = new EnseignantDAO();
    private CoursDAO coursDao = new CoursDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurerAffichageComboBox();
        chargerDonnees();

        // Mettre à jour le reliquat dès qu'on change de prof ou de cours
        enseignantCombo.setOnAction(e -> majReliquat());
        coursCombo.setOnAction(e -> majReliquat());
    }

    private void configurerAffichageComboBox() {
        // Afficher le nom de l'enseignant
        enseignantCombo.setConverter(new StringConverter<Enseignant>() {
            @Override public String toString(Enseignant e) { return (e == null) ? "" : e.getNom(); }
            @Override public Enseignant fromString(String s) { return null; }
        });

        // Afficher le nom du cours
        coursCombo.setConverter(new StringConverter<Cours>() {
            @Override public String toString(Cours c) { return (c == null) ? "" : c.getNom(); }
            @Override public Cours fromString(String s) { return null; }
        });
    }

    private void chargerDonnees() {
        try {
            enseignantCombo.setItems(FXCollections.observableArrayList(ensDao.getAllEnseignants()));
            coursCombo.setItems(FXCollections.observableArrayList(coursDao.getAll()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void majReliquat() {
        Enseignant ens = enseignantCombo.getValue();
        Cours cours = coursCombo.getValue();

        if (ens != null && cours != null) {
            try {
                // On utilise votre requête SQL validée !
                // Note: cours.getTypeCours().getId() récupère l'ID du type (CM, TD, etc.)
                double reste = dao.getHeuresRestantes(ens.getId(), cours.getTypeCours().getId());
                reliquatLabel.setText("Heures restantes : " + reste + " h");

                if (reste <= 0) reliquatLabel.setStyle("-fx-text-fill: red;");
                else reliquatLabel.setStyle("-fx-text-fill: green;");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleValider() {
        Enseignant ens = enseignantCombo.getValue();
        Cours cours = coursCombo.getValue();

        if (ens == null || cours == null || heuresField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs manquants", "Veuillez remplir tous les champs.");
            return;
        }

        try {
            double heuresAAttribuer = Double.parseDouble(heuresField.getText());

            // 1. VÉRIFICATION DU QUOTA (Reliquat)
            double reste = dao.getHeuresRestantes(ens.getId(), cours.getTypeCours().getId());

            if (heuresAAttribuer > reste) {
                showAlert(Alert.AlertType.ERROR, "Dépassement de Charge !",
                        "Cet enseignant n'a plus que " + reste + "h disponibles pour ce type de cours.");
            } else {
                // 2. ENREGISTREMENT
                dao.ajouterAffectation(cours.getId(), ens.getId(), heuresAAttribuer, "2024-2025");
                showAlert(Alert.AlertType.INFORMATION, "Succès", "Affectation enregistrée !");
                heuresField.clear();
                majReliquat(); // Rafraîchir l'affichage du reste
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur format", "Le nombre d'heures est invalide.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur BD", e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String titre, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}