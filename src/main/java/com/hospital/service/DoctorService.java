package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.Doctor;
import com.hospital.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    public long getDoctorCount() {
        return doctorRepository.count();
    }

    public List<Doctor> searchDoctor(String keyword) {

        if(keyword == null || keyword.trim().isEmpty()) {
            return doctorRepository.findAll();
        }

        return doctorRepository
                .findByDoctorNameContainingIgnoreCase(keyword);
    }
}