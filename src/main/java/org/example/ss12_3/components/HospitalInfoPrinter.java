package org.example.ss12_3.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoPrinter implements CommandLineRunner {
    private final String hospitalName;
    private final String hospitalHotline;

    public HospitalInfoPrinter(
            @Value("${hospital.name}") String hospitalName,
            @Value("${hospital.hotline}") String hospitalHotline
    ) {
        this.hospitalName = hospitalName;
        this.hospitalHotline = hospitalHotline;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== HOSPITAL INFORMATION ===");
        System.out.println("Hospital name: " + hospitalName);
        System.out.println("Hospital hotline: " + hospitalHotline);
    }
}
