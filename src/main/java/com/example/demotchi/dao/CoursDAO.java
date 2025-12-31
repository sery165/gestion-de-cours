package com.example.demotchi.dao;

import com.example.demotchi.model.Cours;
// ... (imports) ...
import com.example.demotchi.model.UE;
import com.example.demotchi.model.TypeCours;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoursDAO {

    // 🔹 Récupérer tous les cours
    public List<Cours> getAll() throws SQLException {
        // ... (Implémentation de getAll) ...
        List<Cours> list = new ArrayList<>();

        String sql = "SELECT c.id_cours, c.intitule, c.nb_heures_total, c.nb_groupes, " +
                "u.id_ue, u.code_ue, u.nom_ue, u.annee_universitaire, u.total_etudiants, " +
                "t.id_type, t.nom_type AS nom_type, t.nb_etudiants_max, t.nb_enseignants_par_groupe, t.duree_par_seance " +
                "FROM cours c " +
                "JOIN ue u ON c.id_ue = u.id_ue " +
                "JOIN type_cours t ON c.id_type = t.id_type";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                UE ue = new UE(
                        rs.getInt("id_ue"),
                        rs.getString("code_ue"),
                        rs.getString("nom_ue"),
                        rs.getInt("annee_universitaire"),
                        rs.getInt("total_etudiants")
                );

                TypeCours typeCours = new TypeCours(
                        rs.getInt("id_type"),
                        rs.getString("nom_type"),
                        rs.getInt("nb_etudiants_max"),
                        rs.getInt("nb_enseignants_par_groupe"),
                        rs.getDouble("duree_par_seance")
                );

                Cours c = new Cours(
                        rs.getInt("id_cours"),
                        ue,
                        typeCours,
                        rs.getDouble("nb_heures_total"),
                        rs.getInt("nb_groupes"),
                        rs.getString("intitule")
                );

                list.add(c);
            }
        }
        return list;
    }

    // 🔹 Insérer un nouveau cours
    public void insert(Cours c) throws SQLException {
        String sql = "INSERT INTO cours (intitule, nb_heures_total, nb_groupes, id_ue, id_type) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getNom());
            pstmt.setDouble(2, c.getNbHeuresTotal());
            pstmt.setInt(3, c.getNbGroupes());
            pstmt.setInt(4, c.getUe().getId());
            pstmt.setInt(5, c.getTypeCours().getId());
            pstmt.executeUpdate();

        }
    }
    // ... (getById, update, delete avec throws SQLException) ...
    public Cours getById(int id) throws SQLException {
        // ...
        return null;
    }
    public void update(Cours c) throws SQLException {
        // ...
    }
    public void delete(int id) throws SQLException {
        // ...
    }
}