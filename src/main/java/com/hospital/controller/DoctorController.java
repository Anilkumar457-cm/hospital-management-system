package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/add")
    public String addDoctorForm(Model model) {

        model.addAttribute(
                "doctor",
                new Doctor());

        return "doctor/add-doctor";
    }

    @PostMapping("/save")
    public String saveDoctor(
            @ModelAttribute Doctor doctor) {

        doctorService.saveDoctor(doctor);

        return "redirect:/doctor/list";
    }

    @GetMapping("/list")
    public String doctorList(Model model) {

        model.addAttribute(
                "doctors",
                doctorService.getAllDoctors());

        return "doctor/doctor-list";
    }

    @GetMapping("/edit/{id}")
    public String editDoctor(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "doctor",
                doctorService.getDoctorById(id));

        return "doctor/update-doctor";
    }

    @PostMapping("/update")
    public String updateDoctor(
            @ModelAttribute Doctor doctor) {

        doctorService.saveDoctor(doctor);

        return "redirect:/doctor/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteDoctor(
            @PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return "redirect:/doctor/list";
    }

    @GetMapping("/search")
    public String searchDoctor(
            @RequestParam String keyword,
            Model model) {

        model.addAttribute(
                "doctors",
                doctorService.searchDoctor(keyword));

        return "doctor/doctor-list";
    }
}