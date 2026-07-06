package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Doctor;

public interface DoctorRepository
        extends JpaRepository<Doctor, Long> {

    List<Doctor> findByDoctorNameContainingIgnoreCase(
            String doctorName);

    List<Doctor> findBySpecializationContainingIgnoreCase(
            String specialization);
}