package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hospital.service.AppointmentService;
import com.hospital.service.BillingService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;

@Controller
public class HomeController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private BillingService billingService;

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("totalPatients",
                patientService.getPatientCount());

        model.addAttribute("totalDoctors",
                doctorService.getDoctorCount());

        model.addAttribute("totalAppointments",
                appointmentService.getAppointmentCount());

        model.addAttribute("todayAppointments",
                appointmentService.getTodayAppointments());

        model.addAttribute("completedAppointments",
                appointmentService.getCompletedAppointments());

        model.addAttribute("scheduledAppointments",
                appointmentService.getScheduledAppointments());

        model.addAttribute("totalRevenue",
                billingService.getTotalRevenue());

        return "dashboard";
    }
}