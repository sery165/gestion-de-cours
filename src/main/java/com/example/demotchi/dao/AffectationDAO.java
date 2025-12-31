package com.example.demotchi.dao;

import java.sql.*;

public class AffectationDAO {

    // La méthode de calcul que nous avons testée dans MariaDB
    public double getHeuresRestantes(int idEnseignant, int idType) throws SQLException {
        String sql = "SELECT (cme.max_heures - IFNULL(SUM(a.heures_attribuees), 0)) " +
                "FROM charge_max_enseignant cme " +
                "JOIN cours c ON c.id_type = cme.type_cours_id " +
                "LEFT JOIN affectation a ON a.id_cours = c.id_cours " +
                "AND a.id_enseignant = cme.enseignant_id " +
                "WHERE cme.enseignant_id = ? AND cme.type_cours_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEnseignant);
            ps.setInt(2, idType);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    public void ajouterAffectation(int idCours, int idEns, double heures, String annee) throws SQLException {
        String sql = "INSERT INTO affectation (id_cours, id_enseignant, heures_attribuees, annee_universitaire) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCours);
            ps.setInt(2, idEns);
            ps.setDouble(3, heures);
            ps.setString(4, annee);
            ps.executeUpdate();
        }
    }
}