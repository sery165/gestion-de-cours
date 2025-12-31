package com.example.demotchi;

import com.example.demotchi.dao.UEDAO;
import com.example.demotchi.model.UE;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class UEController implements Initializable {

    @FXML private TableView<UE> ueTable;
    @FXML private TableColumn<UE, String> colNomUE;
    @FXML private TableColumn<UE, String> colCodeUE;

    @FXML private TextField nomUEField;
    @FXML private TextField codeUEField;
    @FXML private Button btnAjouterUE, btnModifierUE, btnSupprimerUE;

    private UEDAO ueDAO;

    // --- C'EST CETTE MÉTHODE QUI RÉSOUT VOTRE ERREUR ---
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.ueDAO = new UEDAO();

        // Liaison des colonnes avec le modèle UE.java
        colNomUE.setCellValueFactory(new PropertyValueFactory<>("nomUE"));
        colCodeUE.setCellValueFactory(new PropertyValueFactory<>("codeUE"));

        chargerDonnees();

        // Gestion de la sélection dans le tableau pour remplir les champs
        ueTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                nomUEField.setText(newSelection.getNomUE());
                codeUEField.setText(newSelection.getCodeUE());
            }
        });
    }

    private void chargerDonnees() {
        try {
            ueTable.getItems().setAll(ueDAO.getAllUE());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ajouterUEAction() {
        try {
            UE nouvelle = new UE(0, codeUEField.getText(), nomUEField.getText(), 0, 0);
            ueDAO.addUE(nouvelle);
            chargerDonnees();
            viderChamps();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void modifierUEAction() {
        UE selection = ueTable.getSelectionModel().getSelectedItem();
        if (selection != null) {
            try {
                UE modifiee = new UE(selection.getId(), codeUEField.getText(), nomUEField.getText(), 0, 0);
                ueDAO.updateUE(modifiee);
                chargerDonnees();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void supprimerUEAction() {
        UE selection = ueTable.getSelectionModel().getSelectedItem();
        if (selection != null) {
            try {
                ueDAO.deleteUE(selection.getId());
                chargerDonnees();
                viderChamps();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void viderChamps() {
        nomUEField.clear();
        codeUEField.clear();
    }
}