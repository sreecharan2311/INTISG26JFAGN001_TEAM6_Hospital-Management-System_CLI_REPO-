package com.cognizant.repository;
import com.cognizant.db.DBConnection;
import com.cognizant.model.Pharmacy;
import java.sql.*;
public class PharmacyDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addPrescription(Pharmacy p) {
        String sql = "INSERT INTO pharmacy (patient_id, prescription) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getPrescription());
            ps.executeUpdate();
            System.out.println("Prescription added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding prescription: " + e.getMessage());
        }
    }

    public void getAllPrescriptions() {
        String sql = "SELECT * FROM pharmacy WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Prescription ID: " + rs.getInt("id") +
                        " | Patient ID: " + rs.getInt("patient_id") +
                        " | Prescription: " + rs.getString("prescription"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching prescriptions: " + e.getMessage());
        }
    }
}

