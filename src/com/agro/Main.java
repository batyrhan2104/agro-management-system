
package com.agro;

import com.agro.model.User;
import com.agro.ui.UserController;
import com.agro.service.ReportGenerator;
import com.agro.service.FileStorageManager;
import com.agro.service.EmailNotificationService;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println(" SMART AGRICULTURE SYSTEM");
        System.out.println("==============================");

        // Create user
        User user = new User(
            101,
            "shabayev",
            "user@example.com",
            "AGRONOMIST"
        );

        // Display user information
        UserController controller = new UserController();
        controller.displayUser(user);

        // Generate report
        ReportGenerator generator = new ReportGenerator();
        String report = generator.generateReport();

        System.out.println("\n" + report);

        // Save report
        FileStorageManager storage = new FileStorageManager();
        storage.saveToFile(report);

        // Send notification
        EmailNotificationService email =
            new EmailNotificationService();

        email.sendNotification(
            "Agriculture report is ready!"
        );

        System.out.println("==============================");
        System.out.println(" PROGRAM FINISHED");
        System.out.println("==============================");
    }
}
