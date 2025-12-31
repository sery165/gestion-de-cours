package com.example.demotchi;

import com.example.demotchi.dao.CoursDAO;
import com.example.demotchi.dao.UEDAO;
import com.example.demotchi.dao.TypeCoursDAO;
import com.example.demotchi.model.Cours;
import com.example.demotchi.model.UE;
import com.example.demotchi.model.TypeCours;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class CoursController implements Initializable {

    @FXML private TableView<Cours> coursTable;
    @FXML private ComboBox<UE> ueComboBox;
    @FXML private ComboBox<TypeCours> typeCoursComboBox;
    @FXML private TextField nomCoursField, heuresField, groupesField;
    @FXML private TableColumn<Cours, String> colNomCours;
    @FXML private TableColumn<Cours, Double> colNbHeures;
    @FXML private TableColumn<Cours, Integer> colNbGroupes;
    @FXML private Label lblTotalHeures; // Ajouté car présent dans le FXML

    private CoursDAO coursDAO = new CoursDAO();
    private UEDAO ueDAO = new UEDAO();
    private TypeCoursDAO typeCoursDAO = new TypeCoursDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colNomCours.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colNbHeures.setCellValueFactory(new PropertyValueFactory<>("nbHeuresTotal"));
        colNbGroupes.setCellValueFactory(new PropertyValueFactory<>("nbGroupes"));

        configurerMenusDeroulants();
        chargerDonnees();
    }

    private void configurerMenusDeroulants() {
        ueComboBox.setConverter(new StringConverter<UE>() {
            @Override public String toString(UE ue) { return (ue == null) ? "" : ue.getNomUE(); }
            @Override public UE fromString(String s) { return null; }
        });

        typeCoursComboBox.setConverter(new StringConverter<TypeCours>() {
            @Override public String toString(TypeCours t) { return (t == null) ? "" : t.getNom(); }
            @Override public TypeCours fromString(String s) { return null; }
        });
    }

    private void chargerDonnees() {
        try {
            ueComboBox.setItems(FXCollections.observableArrayList(ueDAO.getAllUE()));
            typeCoursComboBox.setItems(FXCollections.observableArrayList(typeCoursDAO.getAllTypeCours()));
            coursTable.setItems(FXCollections.observableArrayList(coursDAO.getAll()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- ACTIONS DES BOUTONS (Tous avec @FXML) ---

    @FXML
    private void ajouterCoursAction() {
        try {
            UE ueSelectionnee = ueComboBox.getValue();
            TypeCours typeSelectionne = typeCoursComboBox.getValue();

            if (ueSelectionnee == null || typeSelectionne == null) return;

            Cours nouveau = new Cours(
                    0,
                    ueSelectionnee,
                    typeSelectionne,
                    Double.parseDouble(heuresField.getText()),
                    Integer.parseInt(groupesField.getText()),
                    nomCoursField.getText()
            );

            coursDAO.insert(nouveau);
            chargerDonnees();
            reinitialiserChamps();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void modifierCoursAction() {
        // Logique de modification à implémenter ici
        System.out.println("Modifier cliqué");
    }

    @FXML
    private void supprimerCoursAction() {
        // Logique de suppression à implémenter ici
        System.out.println("Supprimer cliqué");
    }

    @FXML
    private void reinitialiserChamps() {
        nomCoursField.clear();
        heuresField.clear();
        groupesField.clear();
        ueComboBox.setValue(null);
        typeCoursComboBox.setValue(null);
        if (lblTotalHeures != null) lblTotalHeures.setText("0.0");
    }
}