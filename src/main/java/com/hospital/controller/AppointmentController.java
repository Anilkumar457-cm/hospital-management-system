package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.service.AppointmentService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/add")
    public String addAppointmentForm(Model model) {

        model.addAttribute(
                "appointment",
                new Appointment());

        model.addAttribute(
                "patients",
                patientService.getAllPatients());

        model.addAttribute(
                "doctors",
                doctorService.getAllDoctors());

        return "appointment/book-appointment";
    }

    @PostMapping("/save")
    public String saveAppointment(
            @ModelAttribute Appointment appointment,
            @RequestParam Long patientId,
            @RequestParam Long doctorId) {

        Patient patient =
                patientService.getPatientById(patientId);

        Doctor doctor =
                doctorService.getDoctorById(doctorId);

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentService.saveAppointment(
                appointment);

        return "redirect:/appointment/list";
    }

    @GetMapping("/list")
    public String appointmentList(Model model) {

        model.addAttribute(
                "appointments",
                appointmentService.getAllAppointments());

        return "appointment/appointment-list";
    }

    @GetMapping("/edit/{id}")
    public String editAppointment(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "appointment",
                appointmentService.getAppointmentById(id));

        model.addAttribute(
                "patients",
                patientService.getAllPatients());

        model.addAttribute(
                "doctors",
                doctorService.getAllDoctors());

        return "appointment/update-appointment";
    }

    @PostMapping("/update")
    public String updateAppointment(
            @ModelAttribute Appointment appointment,
            @RequestParam Long patientId,
            @RequestParam Long doctorId) {

        Patient patient =
                patientService.getPatientById(patientId);

        Doctor doctor =
                doctorService.getDoctorById(doctorId);

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentService.updateAppointment(
                appointment);

        return "redirect:/appointment/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteAppointment(
            @PathVariable Long id) {

        appointmentService.deleteAppointment(id);

        return "redirect:/appointment/list";
    }
}