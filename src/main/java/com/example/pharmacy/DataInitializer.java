package com.example.pharmacy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public void run(String... args) throws Exception {
        if (medicineRepository.count() == 0) {
            medicineRepository.save(new Medicine("Amoxicillin", "Antibiotic used to treat bacterial infections.", 12.50, 100));
            medicineRepository.save(new Medicine("Paracetamol", "Common painkiller used to treat aches and pain.", 4.00, 500));
            medicineRepository.save(new Medicine("Ibuprofen", "Nonsteroidal anti-inflammatory drug (NSAID).", 6.50, 300));
            medicineRepository.save(new Medicine("Lisinopril", "Used to treat high blood pressure and heart failure.", 15.00, 50));
            medicineRepository.save(new Medicine("Metformin", "Used to treat type 2 diabetes.", 8.20, 150));
            medicineRepository.save(new Medicine("Atorvastatin", "Statin medication used to prevent cardiovascular disease.", 18.00, 80));
        }
    }
}
