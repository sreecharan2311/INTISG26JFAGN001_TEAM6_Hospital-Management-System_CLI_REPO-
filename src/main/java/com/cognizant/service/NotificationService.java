package com.cognizant.service;

import com.cognizant.repository.NotificationDAO;
import com.cognizant.model.Notification;
import java.util.Scanner;
public class NotificationService {
    private final NotificationDAO dao = new NotificationDAO();

    public void sendNotification(Scanner sc) {
        System.out.print("Type: "); String type = sc.nextLine();
        System.out.print("Message: "); String message = sc.nextLine();

        dao.addNotification(new Notification(type, message));
        System.out.println("Notification sent!");
    }

    public void viewNotifications() {
        dao.getAllNotifications();
    }

}
