
package com.agro.service;

public class ReportGenerator {

    public String generateReport() {

        return "AGRO MONITORING REPORT\n"
             + "----------------------\n"
             + "Temperature: 25 C\n"
             + "Humidity: 60%\n"
             + "Soil Moisture: 45%\n"
             + "Status: Normal\n";

    }
}
