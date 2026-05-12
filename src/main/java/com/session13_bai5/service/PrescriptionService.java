package com.session13_bai5.service;

import com.session13_bai5.model.Medicine;
import com.session13_bai5.model.Prescription;
import com.session13_bai5.repository.MedicineRepository;
import com.session13_bai5.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    public void savePrescription(Prescription prescription) {
        if (prescription.getCreatedDate() == null) {
            prescription.setCreatedDate(new Date());
        }
        // Liên kết ngược từ detail sang prescription
        if (prescription.getDetails() != null) {
            prescription.getDetails().forEach(detail -> detail.setPrescription(prescription));
        }
        prescriptionRepository.save(prescription);
    }

    public List<Prescription> searchByPatientCode(String patientCode) {
        return prescriptionRepository.findByPatientCode(patientCode);
    }

    public Prescription getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id);
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }
}
