package com.hospital.hospital.appoinment.repository;

import com.hospital.hospital.appoinment.model.Patient;
import com.hospital.hospital.appoinment.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface PatientReprository extends JpaRepository<Patient,Long> {
    Patient findByUser(User user);
}

