package com.example.demotchi.model;

public class ChargeMaxEnseignant {
    private int id;
    private int enseignantId;
    private int typeCoursId;
    private double maxHeures;

    public ChargeMaxEnseignant(int id, int enseignantId, int typeCoursId, double maxHeures) {
        this.id = id;
        this.enseignantId = enseignantId;
        this.typeCoursId = typeCoursId;
        this.maxHeures = maxHeures;
    }

    // Getters obligatoires pour le TableView
    public int getId() { return id; }
    public int getEnseignantId() { return enseignantId; }
    public int getTypeCoursId() { return typeCoursId; }
    public double getMaxHeures() { return maxHeures; }
}