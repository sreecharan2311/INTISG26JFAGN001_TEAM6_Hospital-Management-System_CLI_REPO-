package com.cognizant.service;

import com.cognizant.repository.DoctorDAO;
import com.cognizant.model.Doctor;
import java.util.Scanner;

public class DoctorService {
    private final DoctorDAO dao = new DoctorDAO();

    public void register(Scanner sc) {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Specialty: "); String specialty = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();

        dao.addDoctor(new Doctor(name, specialty, email));
    }

    public void viewAll() {
        dao.getAllDoctors();
    }
}