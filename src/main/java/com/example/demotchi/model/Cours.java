package com.example.demotchi.model;

public class Cours {
    private int id;              // id_cours
    private UE ue;               // l’UE à laquelle le cours appartient
    private TypeCours typeCours; // CM, TD ou TP
    private double nbHeuresTotal; // nb_heures_total
    private int nbGroupes;       // nb_groupes
    private String intitule;     // nom du cours

    public Cours(int id, UE ue, TypeCours typeCours, double nbHeuresTotal, int nbGroupes, String intitule) {
        this.id = id;
        this.ue = ue;
        this.typeCours = typeCours;
        this.nbHeuresTotal = nbHeuresTotal;
        this.nbGroupes = nbGroupes;
        this.intitule = intitule;
    }

    // Getters et setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public UE getUe() { return ue; }
    public void setUe(UE ue) { this.ue = ue; }

    public TypeCours getTypeCours() { return typeCours; }  // ✅ Type corrigé
    public void setTypeCours(TypeCours typeCours) { this.typeCours = typeCours; }

    public double getNbHeuresTotal() { return nbHeuresTotal; }
    public void setNbHeuresTotal(double nbHeuresTotal) { this.nbHeuresTotal = nbHeuresTotal; }

    public int getNbGroupes() { return nbGroupes; }
    public void setNbGroupes(int nbGroupes) { this.nbGroupes = nbGroupes; }

    public String getNom() { return intitule; } // ✅ ajout pour pouvoir faire c.getNom()
    public void setNom(String intitule) { this.intitule = intitule; }
}
