package com.hospital.hospital.appoinment.repository;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface AppointmentReprository extends JpaRepository<Appointment,Long> {
    List<Appointment> findByDoctor(Doctor doctor);
    List<Appointment> findByPatient(Patient patient);
}




