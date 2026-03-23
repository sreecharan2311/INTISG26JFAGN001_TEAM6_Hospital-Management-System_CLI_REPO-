package com.cognizant.controller;
import com.cognizant.service.*;
import java.util.Scanner;

public class CLIController {
    private final PatientService patientService = new PatientService();
    private final DoctorService doctorService = new DoctorService();
    private final AppointmentService appointmentService = new AppointmentService();
    private final BillingService billingService = new BillingService();
    private final PharmacyService pharmacyService = new PharmacyService();
    private final NotificationService notificationService = new NotificationService();

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Hospital Management CLI ---");
            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Generate Bill");
            System.out.println("8. View Bills");
            System.out.println("9. Add Prescription");
            System.out.println("10. View Prescriptions");
            System.out.println("11. Send Notification");
            System.out.println("12. View Notifications");
            System.out.println("13. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> patientService.register(sc);
                case 2 -> patientService.viewAll();
                case 3 -> doctorService.register(sc);
                case 4 -> doctorService.viewAll();
                case 5 -> appointmentService.book(sc);
                case 6 -> appointmentService.viewAll();
                case 7 -> billingService.generateBill(sc);
                case 8 -> billingService.viewBills();
                case 9 -> pharmacyService.addPrescription(sc);
                case 10 -> pharmacyService.viewPrescriptions();
                case 11 -> notificationService.sendNotification(sc);
                case 12 -> notificationService.viewNotifications();
                case 13 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

}
