package com.hospital.hospital.appoinment.service;

import com.hospital.hospital.appoinment.model.Patient;
import com.hospital.hospital.appoinment.repository.PatientReprository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class patientdetailsService {
    @Autowired
    private PatientReprository patientReprository;
    public void getDetails(String name, int age, String gender, String Contact){
        Patient p=new Patient();
        p.getName();
        p.getAge();
        p.getGender();
        p.getContact();
        patientReprository.save(p);

    }

}
