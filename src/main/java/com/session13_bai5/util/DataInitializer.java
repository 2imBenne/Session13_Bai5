package com.session13_bai5.util;

import com.session13_bai5.model.Medicine;
import com.session13_bai5.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public void run(String... args) throws Exception {
        if (medicineRepository.findAll().isEmpty()) {
            medicineRepository.save(new Medicine(null, "Paracetamol", "Viên", 1000.0));
            medicineRepository.save(new Medicine(null, "Amoxicillin", "Viên", 5000.0));
            medicineRepository.save(new Medicine(null, "Vitamin C", "Viên", 2000.0));
            medicineRepository.save(new Medicine(null, "Decolgen", "Vỉ", 15000.0));
            medicineRepository.save(new Medicine(null, "Panadol Extra", "Vỉ", 20000.0));
        }
    }
}
