package com.cognizant.service;

import com.cognizant.repository.BillingDAO;
import com.cognizant.model.Billing;
import java.util.Scanner;
public class BillingService {
    private final BillingDAO dao = new BillingDAO();

    public void generateBill(Scanner sc) {
        System.out.print("Patient ID: "); int pid = sc.nextInt();
        System.out.print("Amount: "); double amount = sc.nextDouble();
        sc.nextLine();

        dao.addBill(new Billing(pid, amount, "PENDING"));
    }

    public void viewBills() {
        dao.getAllBills();
    }

}
