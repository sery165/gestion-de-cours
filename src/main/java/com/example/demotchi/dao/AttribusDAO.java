package com.example.demotchi.dao;

import com.example.demotchi.model.Attribus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttribusDAO {

    private Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    public double getChargeMax(int ensId, int typeId) throws SQLException {
        String sql = "SELECT max_heures FROM charge_max_enseignant WHERE enseignant_id = ? AND type_cours_id = ?";
        System.out.println("DEBUG SQL: Cherche Max pour ENS_ID=" + ensId + " et TYPE_ID=" + typeId);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ensId);
            ps.setInt(2, typeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("max_heures");
                }
            }
        }
        return 0.0;
    }

    public double getHeuresRestantes(int ensId, int typeId) throws SQLException {
        double max = getChargeMax(ensId, typeId);
        double utilise = 0.0;
        String sql = "SELECT SUM(nombre_heures) FROM attribus WHERE enseignant_id = ? AND type_cours_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ensId);
            ps.setInt(2, typeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) utilise = rs.getDouble(1);
            }
        }
        return max - utilise;
    }

    public void create(Attribus a) throws SQLException {
        String sql = "INSERT INTO attribus (enseignant_id, ue_id, type_cours_id, date_attribution, nombre_heures) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getEnseignantId());
            ps.setInt(2, a.getUeId());
            ps.setInt(3, a.getTypeCoursId());
            ps.setDate(4, a.getDateAttribution());
            ps.setDouble(5, a.getNombreHeures());
            ps.executeUpdate();
        }
    }

    public List<Attribus> findAll() throws SQLException {
        List<Attribus> list = new ArrayList<>();
        String sql = "SELECT * FROM attribus";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Attribus(rs.getInt("id"), rs.getInt("enseignant_id"), rs.getInt("ue_id"),
                        rs.getInt("type_cours_id"), rs.getDate("date_attribution"), rs.getDouble("nombre_heures")));
            }
        }
        return list;
    }
}