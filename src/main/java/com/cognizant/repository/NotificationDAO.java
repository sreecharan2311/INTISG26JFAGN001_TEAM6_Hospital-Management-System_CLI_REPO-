package com.cognizant.repository;

import com.cognizant.db.DBConnection;
import com.cognizant.model.Notification;
import java.sql.*;
public class NotificationDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addNotification(Notification n) {
        String sql = "INSERT INTO notification (type, message) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getType());
            ps.setString(2, n.getMessage());
            ps.executeUpdate();
            System.out.println("Notification saved successfully!");
        } catch (SQLException e) {
            System.out.println("Error saving notification: " + e.getMessage());
        }
    }

    public void getAllNotifications() {
        String sql = "SELECT * FROM notification WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Notification ID: " + rs.getInt("id") +
                        " | Type: " + rs.getString("type") +
                        " | Message: " + rs.getString("message"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching notifications: " + e.getMessage());
        }
    }

}
