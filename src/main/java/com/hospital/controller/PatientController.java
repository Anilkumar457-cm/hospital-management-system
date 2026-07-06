package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@Controller
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/add")
    public String addPatientForm(Model model) {

        model.addAttribute(
                "patient",
                new Patient());

        return "patient/add-patient";
    }

    @PostMapping("/save")
    public String savePatient(
            @ModelAttribute Patient patient) {

        patientService.savePatient(patient);

        return "redirect:/patient/list";
    }

    @GetMapping("/list")
    public String patientList(Model model) {

        model.addAttribute(
                "patients",
                patientService.getAllPatients());

        return "patient/patient-list";
    }

    @GetMapping("/edit/{id}")
    public String editPatient(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "patient",
                patientService.getPatientById(id));

        return "patient/update-patient";
    }

    @PostMapping("/update")
    public String updatePatient(
            @ModelAttribute Patient patient) {

        patientService.savePatient(patient);

        return "redirect:/patient/list";
    }

    @GetMapping("/delete/{id}")
    public String deletePatient(
            @PathVariable Long id) {

        patientService.deletePatient(id);

        return "redirect:/patient/list";
    }

    @GetMapping("/search")
    public String searchPatient(
            @RequestParam String keyword,
            Model model) {

        model.addAttribute(
                "patients",
                patientService.searchPatient(keyword));

        return "patient/patient-list";
    }
}