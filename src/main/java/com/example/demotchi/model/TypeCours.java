package com.example.demotchi.model;

public class TypeCours {
    private int id;
    private String nom; // <-- Le nom du champ est 'nom'
    private int nbEtudiantsMax;
    private int nbEnseignantsParGroupe;
    private double dureeParSeance;

    // --- Constructeurs ---

    public TypeCours(int id, String nom, int nbEtudiantsMax, int nbEnseignantsParGroupe, double dureeParSeance) {
        this.id = id;
        this.nom = nom;
        this.nbEtudiantsMax = nbEtudiantsMax;
        this.nbEnseignantsParGroupe = nbEnseignantsParGroupe;
        this.dureeParSeance = dureeParSeance;
    }

    public TypeCours(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    // --- Getters et Setters Corrigés ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // CORRECTION : Renommé en getNom() pour correspondre au champ 'nom'
    // C'est ce getter que vous utilisez dans TypeCoursDAO (type.getNom())
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNbEtudiantsMax() {
        return nbEtudiantsMax;
    }

    public void setNbEtudiantsMax(int nbEtudiantsMax) {
        this.nbEtudiantsMax = nbEtudiantsMax;
    }

    public int getNbEnseignantsParGroupe() {
        return nbEnseignantsParGroupe;
    }

    public void setNbEnseignantsParGroupe(int nbEnseignantsParGroupe) {
        this.nbEnseignantsParGroupe = nbEnseignantsParGroupe;
    }

    public double getDureeParSeance() {
        return dureeParSeance;
    }

    public void setDureeParSeance(double dureeParSeance) {
        this.dureeParSeance = dureeParSeance;
    }
}