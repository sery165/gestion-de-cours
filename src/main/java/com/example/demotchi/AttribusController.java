package com.example.demotchi;

import com.example.demotchi.dao.*;
import com.example.demotchi.model.Attribus;
import com.example.demotchi.model.Enseignant;
import com.example.demotchi.model.UE;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AttribusController implements Initializable {

    @FXML private ComboBox<Enseignant> enseignantComboBox;
    @FXML private ComboBox<UE> ueComboBox;
    @FXML private ComboBox<String> typeCoursComboBox;
    @FXML private TextField nombreHeuresField;
    @FXML private DatePicker dateAttributionPicker;
    @FXML private Label labelChargeActuelleProf, labelChargeMaxProf, labelHeuresRestantesUE;
    @FXML private Button btnAjouterAttribus, btnVoirDetails;

    @FXML private TableView<Attribus> attributionTable;
    @FXML private TableColumn<Attribus, String> colEnsAtt, colUEAtt, colTypeCoursAtt;
    @FXML private TableColumn<Attribus, Double> colHeuresAtt;
    @FXML private TableColumn<Attribus, Date> colDateAtt;

    private AttribusDAO attribusDAO = new AttribusDAO();
    private EnseignantDAO enseignantDAO = new EnseignantDAO();
    private UEDAO ueDAO = new UEDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurerColonnes();
        chargerDonnees();

        // Une seule liaison pour les boutons
        btnAjouterAttribus.setOnAction(e -> ajouterAttribution());
        btnVoirDetails.setOnAction(e -> afficherTousLesDetailsHeures());

        enseignantComboBox.valueProperty().addListener((obs, old, newVal) -> rafraichirCalculs());
        typeCoursComboBox.valueProperty().addListener((obs, old, newVal) -> rafraichirCalculs());

        dateAttributionPicker.setValue(LocalDate.now());
    }

    private void rafraichirCalculs() {
        Enseignant ens = enseignantComboBox.getValue();
        String typeStr = typeCoursComboBox.getValue();

        if (ens != null && typeStr != null) {
            try {
                int typeId = typeStr.equals("CM") ? 1 : (typeStr.equals("TD") ? 2 : 3);
                double max = attribusDAO.getChargeMax(ens.getId(), typeId);
                double reste = attribusDAO.getHeuresRestantes(ens.getId(), typeId);

                labelChargeMaxProf.setText(max + " h");
                labelChargeActuelleProf.setText((max - reste) + " h");
                labelHeuresRestantesUE.setText(reste + " h");
                labelHeuresRestantesUE.setStyle(reste <= 0 ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
            } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @FXML
    private void afficherTousLesDetailsHeures() {
        Enseignant ens = enseignantComboBox.getValue();

        // Si la ComboBox retourne null, on essaie de forcer la récupération
        if (ens == null) {
            ens = enseignantComboBox.getSelectionModel().getSelectedItem();
        }

        if (ens == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner un enseignant dans la liste avant de cliquer.").show();
            return;
        }

        try {
            double resteCM = attribusDAO.getHeuresRestantes(ens.getId(), 1);
            double resteTD = attribusDAO.getHeuresRestantes(ens.getId(), 2);
            double resteTP = attribusDAO.getHeuresRestantes(ens.getId(), 3);

            String recap = String.format(
                    "Récapitulatif pour M. %s :\n\n- CM restant : %.1f h\n- TD restant : %.1f h\n- TP restant : %.1f h",
                    ens.getNom(), resteCM, resteTD, resteTP
            );

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Détails des Heures");
            alert.setHeaderText("Bilan de charge");
            alert.setContentText(recap);
            alert.showAndWait();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @FXML
    private void ajouterAttribution() {
        try {
            Enseignant ens = enseignantComboBox.getValue();
            UE ue = ueComboBox.getValue();
            String typeStr = typeCoursComboBox.getValue();

            if (ens == null || ue == null || typeStr == null || nombreHeuresField.getText().isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Veuillez remplir tous les champs !").show();
                return;
            }

            double h = Double.parseDouble(nombreHeuresField.getText());
            int typeId = typeStr.equals("CM") ? 1 : (typeStr.equals("TD") ? 2 : 3);
            double reste = attribusDAO.getHeuresRestantes(ens.getId(), typeId);

            if (h > reste) {
                new Alert(Alert.AlertType.ERROR, "Dépassement de quota !").show();
                return;
            }

            attribusDAO.create(new Attribus(0, ens.getId(), ue.getId(), typeId, Date.valueOf(dateAttributionPicker.getValue()), h));
            rafraichirTableau();
            rafraichirCalculs();
            nombreHeuresField.clear();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void chargerDonnees() {
        try {
            enseignantComboBox.setItems(FXCollections.observableArrayList(enseignantDAO.getAllEnseignants()));
            ueComboBox.setItems(FXCollections.observableArrayList(ueDAO.getAllUE()));
            typeCoursComboBox.setItems(FXCollections.observableArrayList("CM", "TD", "TP"));
            rafraichirTableau();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void rafraichirTableau() {
        try { attributionTable.setItems(FXCollections.observableArrayList(attribusDAO.findAll())); }
        catch (SQLException e) { e.printStackTrace(); }
    }

    private void configurerColonnes() {
        colHeuresAtt.setCellValueFactory(new PropertyValueFactory<>("nombreHeures"));
        colDateAtt.setCellValueFactory(new PropertyValueFactory<>("dateAttribution"));
        colTypeCoursAtt.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getTypeCoursId() == 1 ? "CM" : c.getValue().getTypeCoursId() == 2 ? "TD" : "TP"
        ));

        colEnsAtt.setCellValueFactory(cellData -> {
            try {
                Enseignant e = enseignantDAO.getById(cellData.getValue().getEnseignantId());
                return new SimpleStringProperty(e != null ? e.getNom() : "Inconnu");
            } catch (SQLException ex) { return new SimpleStringProperty("Erreur"); }
        });

        colUEAtt.setCellValueFactory(cellData -> {
            try {
                UE ue = ueDAO.getById(cellData.getValue().getUeId());
                return new SimpleStringProperty(ue != null ? ue.getNomUE() : "Inconnu");
            } catch (SQLException ex) { return new SimpleStringProperty("Erreur"); }
        });
    }
}