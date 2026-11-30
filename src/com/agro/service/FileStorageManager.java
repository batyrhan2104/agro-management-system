
package com.agro.service;

import java.io.FileWriter;
import java.io.IOException;

public class FileStorageManager {

    public void saveToFile(String content) {

        try (FileWriter writer =
                new FileWriter("report.txt")) {

            writer.write(content);

            System.out.println("Report saved successfully!");

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
