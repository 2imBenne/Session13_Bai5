package com.session13_bai5.controller;

import com.session13_bai5.model.Prescription;
import com.session13_bai5.model.PrescriptionDetail;
import com.session13_bai5.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @GetMapping
    public String listPrescriptions(@RequestParam(value = "search", required = false) String search, Model model) {
        List<Prescription> prescriptions;
        if (search != null && !search.isEmpty()) {
            prescriptions = prescriptionService.searchByPatientCode(search);
        } else {
            prescriptions = prescriptionService.getAllPrescriptions();
        }
        model.addAttribute("prescriptions", prescriptions);
        model.addAttribute("search", search);
        return "prescription-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Prescription prescription = new Prescription();
        // Mặc định có 1 dòng chi tiết thuốc
        prescription.getDetails().add(new PrescriptionDetail());
        model.addAttribute("prescription", prescription);
        model.addAttribute("medicines", prescriptionService.getAllMedicines());
        return "prescription-form";
    }

    @PostMapping("/save")
    public String savePrescription(@Valid @ModelAttribute("prescription") Prescription prescription,
                                   BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("medicines", prescriptionService.getAllMedicines());
            return "prescription-form";
        }
        prescriptionService.savePrescription(prescription);
        return "redirect:/prescriptions";
    }

    @GetMapping("/detail/{id}")
    public String showDetail(@PathVariable("id") Long id, Model model) {
        Prescription prescription = prescriptionService.getPrescriptionById(id);
        if (prescription == null) {
            return "redirect:/prescriptions";
        }
        model.addAttribute("prescription", prescription);
        return "prescription-detail";
    }
}
