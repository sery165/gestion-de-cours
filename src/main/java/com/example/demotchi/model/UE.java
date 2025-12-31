package com.example.demotchi.model;

public class UE {
    private int id;
    private String codeUE;
    private String nomUE;
    private int credits; // Utilisé comme "Total Étudiants" dans votre DAO
    private int heuresTotales; // Utilisé comme "Année Universitaire" (ou vice-versa) dans votre DAO

    public UE(int id, String codeUE, String nomUE, int credits, int heuresTotales) {
        this.id = id;
        this.codeUE = codeUE;
        this.nomUE = nomUE;
        this.credits = credits;
        this.heuresTotales = heuresTotales;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodeUE() { return codeUE; }
    public void setCodeUE(String codeUE) { this.codeUE = codeUE; }

    public String getNomUE() { return nomUE; }
    public void setNomUE(String nomUE) { this.nomUE = nomUE; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getHeuresTotales() { return heuresTotales; }
    public void setHeuresTotales(int heuresTotales) { this.heuresTotales = heuresTotales; }

    // Méthodes de pont pour que le DAO et le Controller fonctionnent ensemble
    public String getNom() { return nomUE; }
    public String getCode() { return codeUE; }
    public int getTotalEtudiants() { return credits; }
    public String getAnneeUniversitaire() { return String.valueOf(heuresTotales); }

    @Override
    public String toString() {
        return codeUE + " - " + nomUE;
    }
}