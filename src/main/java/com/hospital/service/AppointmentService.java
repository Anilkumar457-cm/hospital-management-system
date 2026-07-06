package com.hospital.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.Appointment;
import com.hospital.model.Billing;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.BillingRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private SmsService smsService;

    public Appointment saveAppointment(
            Appointment appointment) {

        Integer lastToken =
                appointmentRepository.findLastToken(
                        appointment.getDoctor().getDoctorId(),
                        appointment.getAppointmentDate());

        appointment.setTokenNumber(lastToken + 1);

        appointment.setTreatmentFee(
                getTreatmentFee(
                        appointment.getTreatmentType()));

        if(appointment.getStatus() == null ||
                appointment.getStatus().isEmpty()) {

            appointment.setStatus("Scheduled");
        }

        return appointmentRepository.save(
                appointment);
    }

    public Appointment updateAppointment(
            Appointment appointment) {

        Appointment dbAppointment =
                appointmentRepository
                .findById(
                        appointment.getAppointmentId())
                .orElse(null);

        if(dbAppointment == null) {
            return null;
        }

        if("Completed".equalsIgnoreCase(
                appointment.getStatus())
                &&
                !"Completed".equalsIgnoreCase(
                        dbAppointment.getStatus())) {

            double doctorFee =
                    dbAppointment
                    .getDoctor()
                    .getConsultationFee();

            double treatmentFee =
                    dbAppointment
                    .getTreatmentFee();

            double totalAmount =
                    doctorFee + treatmentFee;

            Billing bill = new Billing();

            bill.setPatient(
                    dbAppointment.getPatient());

            bill.setAmount(
                    totalAmount);

            bill.setPaymentStatus(
                    "PAID");

            billingRepository.save(bill);

            smsService.sendSms(

                    dbAppointment
                    .getPatient()
                    .getMobile(),

                    "Appointment Completed. "
                    + "Bill Amount : Rs."
                    + totalAmount
            );
        }

        appointment.setTreatmentFee(
                dbAppointment.getTreatmentFee());

        appointment.setTokenNumber(
                dbAppointment.getTokenNumber());

        return appointmentRepository.save(
                appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(
            Long id) {

        return appointmentRepository
                .findById(id)
                .orElse(null);
    }

    public void deleteAppointment(
            Long id) {

        appointmentRepository.deleteById(id);
    }

    public long getAppointmentCount() {
        return appointmentRepository.count();
    }

    public long getTodayAppointments() {

        return appointmentRepository
                .countByAppointmentDate(
                        LocalDate.now());
    }

    public long getCompletedAppointments() {

        return appointmentRepository
                .countByStatus(
                        "Completed");
    }

    public long getScheduledAppointments() {

        return appointmentRepository
                .countByStatus(
                        "Scheduled");
    }

    private Double getTreatmentFee(
            String treatmentType) {

        if(treatmentType == null)
            return 0.0;

        switch(treatmentType) {

            case "General Checkup":
                return 300.0;

            case "Consultation":
                return 500.0;

            case "Dental Checkup":
                return 800.0;

            case "Eye Checkup":
                return 400.0;

            case "Blood Test":
                return 600.0;

            case "ECG":
                return 1000.0;

            default:
                return 300.0;
        }
    }
}