package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Patient;
import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import com.hospital.hospital.appoinment.repository.DoctorReprository;
import com.hospital.hospital.appoinment.repository.PatientReprository;
import com.hospital.hospital.appoinment.repository.UserReprository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PatientApproveController {
    private PatientReprository patientReprository;
    private AppointmentReprository appointmentReprository;
    private UserReprository userReprository;

    public PatientApproveController(AppointmentReprository appointmentReprository,
                                    PatientReprository patientReprository, UserReprository userReprository) {
        this.appointmentReprository = appointmentReprository;

        this.patientReprository = patientReprository;
        this.userReprository = userReprository;
    }
    @GetMapping("/patient/approved")
    public String PatientRequest(Model model){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        User user=userReprository.findByUsername(username);
        Patient patient=patientReprository.findByUser(user);
        List<Appointment> appointment = appointmentReprository.findByPatient(patient);
        model.addAttribute("appointment",appointment);
        return "patient-approved-page";

    }

}
