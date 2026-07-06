package com.hospital.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.model.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    long countByStatus(String status);

    long countByAppointmentDate(
            LocalDate appointmentDate);

    @Query("""
            SELECT COALESCE(MAX(a.tokenNumber),0)
            FROM Appointment a
            WHERE a.doctor.doctorId=:doctorId
            AND a.appointmentDate=:appointmentDate
           """)
    Integer findLastToken(
            Long doctorId,
            LocalDate appointmentDate);

    boolean existsByDoctorDoctorIdAndAppointmentDateAndAppointmentTime(
            Long doctorId,
            LocalDate appointmentDate,
            String appointmentTime);
}