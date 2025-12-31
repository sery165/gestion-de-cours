package com.example.demotchi.model;

import javafx.beans.property.*;
import java.sql.Date;

public class Attribus {

    // --- CHAMPS DE LA TABLE ---
    private final IntegerProperty id;
    private final ObjectProperty<Integer> enseignantId;
    private final ObjectProperty<Integer> ueId;
    private final ObjectProperty<Integer> typeCoursId;
    private final ObjectProperty<Date> dateAttribution;
    private final DoubleProperty nombreHeures; // Utilisé pour des valeurs décimales (ex: 1.5h)

    // Propriétés pour affichage des noms dans la TableView
    private final StringProperty enseignantNom = new SimpleStringProperty("N/A");
    private final StringProperty ueNom = new SimpleStringProperty("N/A");
    private final StringProperty typeCoursNom = new SimpleStringProperty("N/A");


    // --- CONSTRUCTEUR COMPLET (pour la lecture depuis le DAO) ---
    public Attribus(int id, Integer enseignantId, Integer ueId, Integer typeCoursId, Date dateAttribution, double nombreHeures) {
        this.id = new SimpleIntegerProperty(id);
        this.enseignantId = new SimpleObjectProperty<>(enseignantId);
        this.ueId = new SimpleObjectProperty<>(ueId);
        this.typeCoursId = new SimpleObjectProperty<>(typeCoursId);
        this.dateAttribution = new SimpleObjectProperty<>(dateAttribution);
        this.nombreHeures = new SimpleDoubleProperty(nombreHeures);
    }

    // --- CONSTRUCTEUR POUR LA CRÉATION ---
    public Attribus(Integer enseignantId, Integer ueId, Integer typeCoursId, Date dateAttribution, double nombreHeures) {
        this(-1, enseignantId, ueId, typeCoursId, dateAttribution, nombreHeures);
    }

    // --- ACCESSEURS (Getters) ---

    public int getId() { return id.get(); }
    public Integer getEnseignantId() { return enseignantId.get(); }
    public Integer getUeId() { return ueId.get(); }
    public Integer getTypeCoursId() { return typeCoursId.get(); }
    public Date getDateAttribution() { return dateAttribution.get(); }
    public double getNombreHeures() { return nombreHeures.get(); }

    // --- ACCESSEURS DE PROPRIÉTÉS (pour la liaison JavaFX) ---

    public IntegerProperty idProperty() { return id; }
    public ObjectProperty<Integer> enseignantIdProperty() { return enseignantId; }
    public ObjectProperty<Integer> ueIdProperty() { return ueId; }
    public ObjectProperty<Integer> typeCoursIdProperty() { return typeCoursId; }
    public ObjectProperty<Date> dateAttributionProperty() { return dateAttribution; }
    public DoubleProperty nombreHeuresProperty() { return nombreHeures; }

    public StringProperty enseignantNomProperty() { return enseignantNom; }
    public StringProperty ueNomProperty() { return ueNom; }
    public StringProperty typeCoursNomProperty() { return typeCoursNom; }

    // --- Mutateurs de noms (utilisés par le DAO/Service) ---
    public void setEnseignantNom(String nom) { this.enseignantNom.set(nom); }
    public void setUeNom(String nom) { this.ueNom.set(nom); }
    public void setTypeCoursNom(String nom) { this.typeCoursNom.set(nom); }

    // Vous pouvez également ajouter des setters pour les champs si nécessaire:
    /*
    public void setEnseignantId(Integer enseignantId) { this.enseignantId.set(enseignantId); }
    public void setUeId(Integer ueId) { this.ueId.set(ueId); }
    public void setTypeCoursId(Integer typeCoursId) { this.typeCoursId.set(typeCoursId); }
    public void setDateAttribution(Date dateAttribution) { this.dateAttribution.set(dateAttribution); }
    public void setNombreHeures(double nombreHeures) { this.nombreHeures.set(nombreHeures); }
    */
}