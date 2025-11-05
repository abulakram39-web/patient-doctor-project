package com.hospital.hospital.appoinment.repository;
import com.hospital.hospital.appoinment.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface DoctorReprository extends JpaRepository<Doctor,Long>{
    Doctor findByUser(User user);
}






