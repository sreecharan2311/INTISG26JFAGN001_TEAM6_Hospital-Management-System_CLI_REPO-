package com.cognizant.repository;
import com.cognizant.db.DBConnection;
import com.cognizant.model.Billing;
import java.sql.*;
public class BillingDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addBill(Billing b) {
        String sql = "INSERT INTO billing (patient_id, amount, status) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, b.getPatientId());
            ps.setDouble(2, b.getAmount());
            ps.setString(3, b.getStatus());
            ps.executeUpdate();
            System.out.println("Bill generated successfully!");
        } catch (SQLException e) {
            System.out.println("Error generating bill: " + e.getMessage());
        }
    }

    public void getAllBills() {
        String sql = "SELECT * FROM billing WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Bill ID: " + rs.getInt("id") +
                        " | Patient ID: " + rs.getInt("patient_id") +
                        " | Amount: " + rs.getDouble("amount") +
                        " | Status: " + rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching bills: " + e.getMessage());
        }
    }

}
