package com.example.demotchi.controller;

import com.example.demotchi.CoursController;
import com.example.demotchi.EnseignantController;
import com.example.demotchi.UEController;
import com.example.demotchi.model.Cours;
import com.example.demotchi.model.Enseignant;
import com.example.demotchi.model.UE;

import java.util.Collections; // Import nécessaire
import java.util.List;

public class MainController {

    private final EnseignantController enseignantController;
    private final CoursController coursController;
    private final UEController ueController;

    public MainController() {
        // L'instanciation des contrôleurs est généralement gérée par FXML dans une application JavaFX.
        // Nous conservons votre instanciation directe pour le moment.
        this.enseignantController = new EnseignantController();
        this.coursController = new CoursController();
        this.ueController = new UEController();
    }

    // --- ACCESSEURS ---
    public EnseignantController getEnseignantController() {
        return enseignantController;
    }

    public CoursController getCoursController() {
        return coursController;
    }

    public UEController getUeController() {
        return ueController;
    }

    // --- LOGIQUE D'AFFICHAGE SIMULÉE ---

    /**
     * Affiche toutes les UE et leurs cours.
     * ⚠️ NOTE: Les appels aux méthodes statiques (UEController.ue())
     * et aux méthodes inexistantes (coursController.Cours()) ont été
     * remplacés par des appels simulés (Collections.emptyList()) pour compiler.
     */
    public void afficherUEsAvecEnseignants() {

        // 🛑 CORRECTION : Remplacement de l'appel statique par une liste vide simulée.
        // Vous devrez remplacer ceci par un appel à votre DAO réel : ueController.chargerUEs() ou similaire.
        List<UE> ues = Collections.emptyList(); // Simulation de ueController.ue()

        System.out.println("--- AFFICHAGE DES UES ET COURS ---");

        for (UE ue : ues) {
            System.out.println("\nUE : " + ue.getNomUE());

            // 🛑 CORRECTION : Remplacement de l'appel inexistant Cours() par une liste vide simulée.
            // Vous devrez remplacer ceci par un appel à votre DAO réel : coursController.getCoursParUE(ue.getId())
            List<Cours> coursUE = Collections.emptyList(); // Simulation de coursController.Cours()

            for (Cours c : coursUE) {

                if (c.getUe().getId() == ue.getId()) {
                    System.out.println("  Cours : " + c.getNom()
                            + " | Type : " + c.getTypeCours().getNom()
                    );
                }
            }
        }
    }
}