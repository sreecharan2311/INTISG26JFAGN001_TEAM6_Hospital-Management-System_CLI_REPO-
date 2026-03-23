package com.cognizant.service;

import com.cognizant.repository.PatientDAO;
import com.cognizant.model.Patient;
import java.util.Scanner;
public class PatientService {
    private final PatientDAO dao = new PatientDAO();

    public void register(Scanner sc) {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Username: "); String username = sc.nextLine();
        System.out.print("Mobile: "); String mobile = sc.nextLine();
        System.out.print("Gender: "); String gender = sc.nextLine();

        dao.addPatient(new Patient(name, email, username, mobile, gender));
    }

    public void viewAll() {
        dao.getAllPatients();
    }

}
