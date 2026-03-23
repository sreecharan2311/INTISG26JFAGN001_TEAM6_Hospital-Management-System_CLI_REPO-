package com.cognizant.repository;

import com.cognizant.db.DBConnection;
import com.cognizant.model.Appointment;
import java.sql.*;
public class AppointmentDAO {
    private final Connection conn = DBConnection.getConnection();

    public void addAppointment(Appointment a) {
        String sql = "INSERT INTO appointment (patient_id, doctor_id, date) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setString(3, a.getDate());
            ps.executeUpdate();
            System.out.println("Appointment booked successfully!");
        } catch (SQLException e) {
            System.out.println("Error booking appointment: " + e.getMessage());
        }
    }

    public void getAllAppointments() {
        String sql = "SELECT * FROM appointment WHERE deleted = FALSE";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Appointment ID: " + rs.getInt("id") +
                        " | Patient ID: " + rs.getInt("patient_id") +
                        " | Doctor ID: " + rs.getInt("doctor_id") +
                        " | Date: " + rs.getDate("date"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching appointments: " + e.getMessage());
        }
    }

}
