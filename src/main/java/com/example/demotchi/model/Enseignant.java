package com.example.demotchi.model;

public class Enseignant {
    private int id;
    private String nom;
    private String prenom;
    private String grade;
    private String statut;
    private String email;

    // Constructeur
    public Enseignant(int id, String nom, String prenom, String grade, String statut, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.grade = grade;
        this.statut = statut;
        this.email = email;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Indispensable pour l'affichage dans la ComboBox des Attributions
    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}