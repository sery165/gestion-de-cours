package com.example.demotchi;

import com.example.demotchi.dao.ChargeMaxEnseignantDAO;
import com.example.demotchi.dao.EnseignantDAO;
import com.example.demotchi.dao.TypeCoursDAO;
import com.example.demotchi.model.ChargeMaxEnseignant;
import com.example.demotchi.model.Enseignant;
import com.example.demotchi.model.TypeCours;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.SQLException;

public class ChargeMaxController {

    @FXML private ComboBox<Enseignant> enseignantComboBox;
    @FXML private ComboBox<TypeCours> typeCoursComboBox;
    @FXML private TextField maxHeuresField;
    @FXML private TableView<ChargeMaxEnseignant> chargeMaxTable;
    @FXML private TableColumn<ChargeMaxEnseignant, Integer> colId;
    @FXML private TableColumn<ChargeMaxEnseignant, String> colEnseignant;
    @FXML private TableColumn<ChargeMaxEnseignant, String> colType;
    @FXML private TableColumn<ChargeMaxEnseignant, Double> colMax;

    private ChargeMaxEnseignantDAO chargeDAO = new ChargeMaxEnseignantDAO();
    private EnseignantDAO ensDAO = new EnseignantDAO();
    private TypeCoursDAO typeDAO = new TypeCoursDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMax.setCellValueFactory(new PropertyValueFactory<>("maxHeures"));

        colEnseignant.setCellValueFactory(cellData -> {
            try {
                Enseignant e = ensDAO.getById(cellData.getValue().getEnseignantId());
                return new SimpleStringProperty(e != null ? e.getNom() : "Inconnu");
            } catch (SQLException ex) { return new SimpleStringProperty("Erreur"); }
        });

        colType.setCellValueFactory(cellData -> {
            int tid = cellData.getValue().getTypeCoursId();
            return new SimpleStringProperty(tid == 1 ? "CM" : tid == 2 ? "TD" : "TP");
        });

        try {
            enseignantComboBox.setItems(FXCollections.observableArrayList(ensDAO.getAllEnseignants()));
            typeCoursComboBox.setItems(FXCollections.observableArrayList(typeDAO.getAllTypeCours()));
        } catch (SQLException e) { e.printStackTrace(); }

        refreshTable();
    }

    @FXML
    private void handleEnregistrerMaxCharge() {
        try {
            Enseignant e = enseignantComboBox.getValue();
            TypeCours t = typeCoursComboBox.getValue();
            if (e != null && t != null && !maxHeuresField.getText().isEmpty()) {
                chargeDAO.upsert(e.getId(), t.getId(), Double.parseDouble(maxHeuresField.getText()));
                refreshTable();
                maxHeuresField.clear();
            }
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    @FXML private void handleSupprimerMaxCharge() {
        ChargeMaxEnseignant s = chargeMaxTable.getSelectionModel().getSelectedItem();
        if (s != null) {
            try { chargeDAO.delete(s.getId()); refreshTable(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @FXML private void reinitialiserChamps() {
        enseignantComboBox.setValue(null);
        typeCoursComboBox.setValue(null);
        maxHeuresField.clear();
    }

    private void refreshTable() {
        try { chargeMaxTable.setItems(FXCollections.observableArrayList(chargeDAO.findAll())); }
        catch (SQLException e) { e.printStackTrace(); }
    }
}