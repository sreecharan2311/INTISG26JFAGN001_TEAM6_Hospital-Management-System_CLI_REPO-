package com.cognizant.service;
import com.cognizant.repository.PharmacyDAO;
import com.cognizant.model.Pharmacy;
import java.util.Scanner;
public class PharmacyService {
    private final PharmacyDAO dao = new PharmacyDAO();

    public void addPrescription(Scanner sc) {
        System.out.print("Patient ID: "); int pid = sc.nextInt();
        sc.nextLine();
        System.out.print("Prescription: "); String prescription = sc.nextLine();

        dao.addPrescription(new Pharmacy(pid, prescription));
    }

    public void viewPrescriptions() {
        dao.getAllPrescriptions();
    }

}
