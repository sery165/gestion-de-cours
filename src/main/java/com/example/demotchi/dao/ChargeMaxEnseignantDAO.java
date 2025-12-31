package com.example.demotchi.dao;

import com.example.demotchi.model.ChargeMaxEnseignant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChargeMaxEnseignantDAO {

    private static final String TABLE_NAME = "charge_max_enseignant";

    public void upsert(int enseignantId, int typeCoursId, double maxHeures) throws SQLException {
        String sql = "INSERT INTO " + TABLE_NAME + " (enseignant_id, type_cours_id, max_heures) " +
                "VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE max_heures = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enseignantId);
            ps.setInt(2, typeCoursId);
            ps.setDouble(3, maxHeures);
            ps.setDouble(4, maxHeures);
            ps.executeUpdate();
        }
    }

    public List<ChargeMaxEnseignant> findAll() throws SQLException {
        List<ChargeMaxEnseignant> list = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new ChargeMaxEnseignant(
                        rs.getInt("id"),
                        rs.getInt("enseignant_id"),
                        rs.getInt("type_cours_id"),
                        rs.getDouble("max_heures")));
            }
        }
        return list;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}