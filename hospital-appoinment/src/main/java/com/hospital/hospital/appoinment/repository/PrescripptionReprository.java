package com.hospital.hospital.appoinment.repository;

import com.hospital.hospital.appoinment.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;


    public interface PrescripptionReprository extends JpaRepository<Prescription,Long> {}

