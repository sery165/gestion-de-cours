package com.example.demotchi.dao;

import com.example.demotchi.model.UE;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UEDAO {

    private final String url = "jdbc:mariadb://localhost:3306/partage_cours";
    private final String user = "root";
    private final String password = "MOREL1234";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // --- AJOUTER UNE UE ---
    public void addUE(UE ue) throws SQLException {
        String sql = "INSERT INTO ue (code_ue, nom_ue) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ue.getCodeUE());
            pstmt.setString(2, ue.getNomUE());
            pstmt.executeUpdate();
        }
    }

    // --- MODIFIER UNE UE ---
    public void updateUE(UE ue) throws SQLException {
        String sql = "UPDATE ue SET code_ue = ?, nom_ue = ? WHERE id_ue = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ue.getCodeUE());
            pstmt.setString(2, ue.getNomUE());
            pstmt.setInt(3, ue.getId());
            pstmt.executeUpdate();
        }
    }

    // --- SUPPRIMER UNE UE ---
    public void deleteUE(int id) throws SQLException {
        String sql = "DELETE FROM ue WHERE id_ue = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // --- RECUPERER TOUTES LES UE ---
    public List<UE> getAllUE() throws SQLException {
        List<UE> liste = new ArrayList<>();
        String sql = "SELECT * FROM ue";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                // On passe les 5 paramètres requis par votre constructeur de modèle
                liste.add(new UE(
                        rs.getInt("id_ue"),
                        rs.getString("code_ue"),
                        rs.getString("nom_ue"),
                        0,
                        0
                ));
            }
        }
        return liste;
    }

    // --- TROUVER PAR ID ---
    public UE getById(int id) throws SQLException {
        String sql = "SELECT * FROM ue WHERE id_ue = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new UE(rs.getInt("id_ue"), rs.getString("code_ue"), rs.getString("nom_ue"), 0, 0);
                }
            }
        }
        return null;
    }
}