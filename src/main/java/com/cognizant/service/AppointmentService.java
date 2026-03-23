package com.cognizant.service;

import com.cognizant.repository.AppointmentDAO;
import com.cognizant.model.Appointment;
import java.util.Scanner;
public class AppointmentService {
    private final AppointmentDAO dao = new AppointmentDAO();

    public void book(Scanner sc) {
        System.out.print("Patient ID: "); int pid = sc.nextInt();
        System.out.print("Doctor ID: "); int did = sc.nextInt();
        sc.nextLine();
        System.out.print("Date (YYYY-MM-DD): "); String date = sc.nextLine();

        dao.addAppointment(new Appointment(pid, did, date));
    }

    public void viewAll() {
        dao.getAllAppointments();
    }

}
