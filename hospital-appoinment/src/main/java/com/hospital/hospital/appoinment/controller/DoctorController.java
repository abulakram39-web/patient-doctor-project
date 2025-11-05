package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import com.hospital.hospital.appoinment.repository.DoctorReprository;
import com.hospital.hospital.appoinment.repository.UserReprository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DoctorController {

    private UserReprository userReprository;
    private AppointmentReprository appointmentReprository;
    private DoctorReprository doctorReprository;


    public DoctorController(UserReprository userReprository, DoctorReprository doctorReprository,AppointmentReprository appointmentReprository) {


        this.appointmentReprository=appointmentReprository;
        this.userReprository=userReprository;
        this.doctorReprository=doctorReprository;
    }


    @GetMapping("/doctor/home")
    public String doctorHome(){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user= userReprository.findByUsername(username);
        Doctor doctor= doctorReprository.findByUser(user);
        if(doctor==null){
            return "redirect:/register-doctor";
        }
        return "redirect:/doctor/dashboard";

    }
    @PostMapping("/doctor/save")
    public String saveDoctor(@ModelAttribute Doctor doctor){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user=userReprository.findByUsername(username);
        doctor.setUser(user);
        doctorReprository.save(doctor);
        List<Appointment> appointments=appointmentReprository.findByDoctor(doctor);
        doctor.setAppointments(appointments);
        doctorReprository.save(doctor);
        return "redirect:/doctor/dashboard";
    }
    @GetMapping("/doctor/dashboard")
    public String getDocter(Model model){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user= userReprository.findByUsername(username);
        Doctor doctor= doctorReprository.findByUser(user);
        List<Appointment> appointment=appointmentReprository.findByDoctor(doctor);

        model.addAttribute("doctor",doctor);
        model.addAttribute("appointment",appointment);
        return "doctordashboard";
    }

    @PostMapping("/doctor/approve")
    public String Approve(@RequestParam("appointmentId") Long id){
        Appointment ap=appointmentReprository.findById(id).orElse(null);
        ap.setStatus("approve");
        appointmentReprository.save(ap);
        return "redirect:/doctor/dashboard";
    }

    @PostMapping("/doctor/reject")
    public String Reject(@RequestParam("appointmentId") Long id){
        Appointment ap=appointmentReprository.findById(id).orElse(null);
        ap.setStatus("reject");
        appointmentReprository.save(ap);
        return "redirect:/doctor/dashboard";
    }

}
