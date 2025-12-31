package com.example.demotchi.dao;

import com.example.demotchi.model.Enseignant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnseignantDAO {

    private final String url = "jdbc:mariadb://localhost:3306/partage_cours";
    private final String user = "root";
    private final String password = "MOREL1234";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // --- AJOUT DE LA MÉTHODE MANQUANTE (Pour corriger l'erreur du Controller) ---
    public Enseignant getById(int id) throws SQLException {
        String sql = "SELECT * FROM enseignant WHERE id_enseignant = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Enseignant(
                            rs.getInt("id_enseignant"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("grade"),
                            rs.getString("statut"),
                            rs.getString("email")
                    );
                }
            }
        }
        return null;
    }

    // --- RESTE DE VOS MÉTHODES ---

    public void addEnseignant(Enseignant e) throws SQLException {
        String sql = "INSERT INTO enseignant (nom, prenom, grade, statut, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, e.getNom());
            pstmt.setString(2, e.getPrenom());
            pstmt.setString(3, e.getGrade());
            pstmt.setString(4, e.getStatut());
            pstmt.setString(5, e.getEmail());
            pstmt.executeUpdate();
        }
    }

    public List<Enseignant> getAllEnseignants() throws SQLException {
        List<Enseignant> liste = new ArrayList<>();
        String sql = "SELECT * FROM enseignant";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Enseignant(
                        rs.getInt("id_enseignant"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("grade"),
                        rs.getString("statut"),
                        rs.getString("email")
                ));
            }
        }
        return liste;
    }

    public void updateEnseignant(Enseignant e) throws SQLException {
        String sql = "UPDATE enseignant SET nom=?, prenom=?, grade=?, statut=?, email=? WHERE id_enseignant=?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, e.getNom());
            pstmt.setString(2, e.getPrenom());
            pstmt.setString(3, e.getGrade());
            pstmt.setString(4, e.getStatut());
            pstmt.setString(5, e.getEmail());
            pstmt.setInt(6, e.getId());
            pstmt.executeUpdate();
        }
    }

    public void deleteEnseignant(int id) throws SQLException {
        String sql = "DELETE FROM enseignant WHERE id_enseignant = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}