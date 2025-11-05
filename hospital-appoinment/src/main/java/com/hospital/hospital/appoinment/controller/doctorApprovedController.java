package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Doctor;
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
public class doctorApprovedController {

    private PatientReprository patientReprository;
    private AppointmentReprository appointmentReprository;
    private DoctorReprository doctorReprository;
    private UserReprository userReprository;

    public doctorApprovedController(AppointmentReprository appointmentReprository, DoctorReprository doctorReprository,
                                    PatientReprository patientReprository, UserReprository userReprository) {
        this.appointmentReprository = appointmentReprository;
        this.doctorReprository = doctorReprository;
        this.patientReprository = patientReprository;
        this.userReprository = userReprository;
    }
    @GetMapping("/doctor/approved")
    public String DoctorApproved(Model model){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        User user=userReprository.findByUsername(username);
        Doctor doctor=doctorReprository.findByUser(user);
        List<Appointment> appointment = appointmentReprository.findByDoctor(doctor);
        model.addAttribute("appointment",appointment);
        return "doctor-approved-page";




    }
}

