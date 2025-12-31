package com.example.demotchi;

public class UE {
    private int id;
    private String codeUE;
    private String nomUE;
    private int credits;
    private int heuresTotales;

    // Constructeur
    public UE(int id, String codeUE, String nomUE, int credits, int heuresTotales) {
        this.id = id;
        this.codeUE = codeUE;
        this.nomUE = nomUE;
        this.credits = credits;
        this.heuresTotales = heuresTotales;
    }

    // Getters et Setters standards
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

    // --- CORRECTION DES MÉTHODES QUI POSAIENT ERREUR ---

    // Cette méthode permet à votre MainController d'utiliser .getNom()
    public String getNom() {
        return nomUE;
    }

    // Cette méthode permet d'utiliser .getCode()
    public String getCode() {
        return codeUE;
    }

    // Indispensable pour l'affichage dans les listes (ComboBox)
    @Override
    public String toString() {
        return codeUE + " - " + nomUE;
    }
}