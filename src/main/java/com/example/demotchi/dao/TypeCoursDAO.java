package com.example.demotchi.dao;

import com.example.demotchi.model.TypeCours;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Assumons l'existence de la classe utilitaire DBConnection
public class TypeCoursDAO {

    // --- 1. CREATE (Ajouter) ---
    public void ajouterTypeCours(TypeCours typeCours) throws SQLException {
        // CORRECTION SQL : Utilisation des noms de colonnes exacts de MariaDB
        String sql = "INSERT INTO type_cours (nom_type, nb_etudiants_max, nb_enseignants_par_groupe, duree_par_seance) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             // Ajouter RETURN_GENERATED_KEYS pour récupérer l'ID
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // CORRECTION JAVA : Utilisation du getter standard getNom()
            ps.setString(1, typeCours.getNom());
            ps.setInt(2, typeCours.getNbEtudiantsMax());
            ps.setInt(3, typeCours.getNbEnseignantsParGroupe());
            ps.setDouble(4, typeCours.getDureeParSeance());

            ps.executeUpdate();

            // Récupérer et définir l'ID généré
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    typeCours.setId(rs.getInt(1));
                }
            }
        }
    }

    // --- 2. READ (Récupérer tout) ---
    public List<TypeCours> getAllTypeCours() throws SQLException {
        List<TypeCours> list = new ArrayList<>();
        String sql = "SELECT id_type, nom_type, nb_etudiants_max, nb_enseignants_par_groupe, duree_par_seance FROM type_cours";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new TypeCours(
                        // CORRECTION SQL : Utilisation des noms de colonnes exacts
                        rs.getInt("id_type"),
                        rs.getString("nom_type"),
                        rs.getInt("nb_etudiants_max"),
                        rs.getInt("nb_enseignants_par_groupe"),
                        rs.getDouble("duree_par_seance")
                ));
            }
        }
        return list;
    }

    // --- 3. UPDATE (Modifier) ---
    public void modifierTypeCours(TypeCours typeCours) throws SQLException {
        // CORRECTION SQL : Utilisation des noms de colonnes exacts et de id_type
        String sql = "UPDATE type_cours SET nom_type=?, nb_etudiants_max=?, nb_enseignants_par_groupe=?, duree_par_seance=? WHERE id_type=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // CORRECTION JAVA : Utilisation du getter standard getNom()
            ps.setString(1, typeCours.getNom());
            ps.setInt(2, typeCours.getNbEtudiantsMax());
            ps.setInt(3, typeCours.getNbEnseignantsParGroupe());
            ps.setDouble(4, typeCours.getDureeParSeance());
            // CORRECTION SQL : id_type
            ps.setInt(5, typeCours.getId());
            ps.executeUpdate();
        }
    }

    // --- 4. DELETE (Supprimer) ---
    public void supprimerTypeCours(int id) throws SQLException {
        // CORRECTION SQL : Utilisation de id_type
        String sql = "DELETE FROM type_cours WHERE id_type = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}