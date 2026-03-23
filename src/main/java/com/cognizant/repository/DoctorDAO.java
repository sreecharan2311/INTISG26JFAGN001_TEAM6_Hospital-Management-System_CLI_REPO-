package com.cognizant.repository;

import com.cognizant.db.DBConnection;
import com.cognizant.model.Doctor;
import java.sql.*;

public class DoctorDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addDoctor(Doctor d) {
        String sql = "INSERT INTO doctor (name, specialty, email) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setString(3, d.getEmail());
            ps.executeUpdate();
            System.out.println("Doctor added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding doctor: " + e.getMessage());
        }
    }

    public void getAllDoctors() {
        String sql = "SELECT * FROM doctor WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") +
                        " | " + rs.getString("specialty") + " | " + rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching doctors: " + e.getMessage());
        }
    }
}