package com.cognizant.repository;

import com.cognizant.db.DBConnection;
import com.cognizant.model.Patient;
import java.sql.*;

public class PatientDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addPatient(Patient p) {
        String sql = "INSERT INTO patient (name, email, username, mobile_number, gender) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getUsername());
            ps.setString(4, p.getMobile());
            ps.setString(5, p.getGender());
            ps.executeUpdate();
            System.out.println("Patient added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding patient: " + e.getMessage());
        }
    }

    public void getAllPatients() {
        String sql = "SELECT * FROM patient WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") +
                        " | " + rs.getString("email") + " | " + rs.getString("mobile_number"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching patients: " + e.getMessage());
        }
    }
}