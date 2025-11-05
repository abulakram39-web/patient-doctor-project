package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.model.Patient;
import com.hospital.hospital.appoinment.model.User;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import com.hospital.hospital.appoinment.repository.DoctorReprository;
import com.hospital.hospital.appoinment.repository.PatientReprository;
import com.hospital.hospital.appoinment.repository.UserReprository;
import com.hospital.hospital.appoinment.service.UserService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class PatientController {

    private final UserReprository userReprository;
    private final PatientReprository patientReprository;
    private final DoctorReprository doctorReprository;
    private final AppointmentReprository appointmentReprository;

    public PatientController(AppointmentReprository appointmentReprository,DoctorReprository doctorReprository,PatientReprository patientReprository, UserService userService,UserReprository userReprository) {

        this.userReprository=userReprository;
        this.patientReprository=patientReprository;
        this.doctorReprository=doctorReprository;
        this.appointmentReprository=appointmentReprository;
    }
    @GetMapping("/patient/home")
    public String patientHome(){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user= userReprository.findByUsername(username);
        Patient patient= patientReprository.findByUser(user);
        if(patient==null){
            return "redirect:/register-patient";
        }
        return "redirect:/patient/dashboard";

    }
    @PostMapping("/patient/save")
    public String savePatient(@ModelAttribute Patient patient) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userReprository.findByUsername(username);
        patient.setUser(user);
        patientReprository.save(patient);
        return "redirect:/patient/dashboard";
    }

    @GetMapping("/patient/dashboard")
    public String patientDashboard(Model model){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        User user=userReprository.findByUsername(username);
        Patient patient=patientReprository.findByUser(user);
        model.addAttribute("patient",patient);
        List<Doctor> doctor=doctorReprository.findAll();
        model.addAttribute("doctor",doctor);



                return "patientDashboard";

    }
    @GetMapping("/appointment/form")
    public String ShowAppointmentForm(@RequestParam("doctorId") Long doctorId,Model model){
        Doctor doctor=doctorReprository.findById(doctorId).orElseThrow(null);
        model.addAttribute("doctor",doctor);
        return "appointment-form";
    }
    @PostMapping("/appointment/save")
    public String sendRequestAppointment(@RequestParam("doctorId") Long doctorId, @RequestParam("date")
                                       @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate date,
                                         @RequestParam("reason") String reason, Model model){
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user=userReprository.findByUsername(username);
        Patient patient=patientReprository.findByUser(user);

        Doctor doctor=doctorReprository.findById(doctorId).orElse(null);
        Appointment ap=new Appointment();
        ap.setPatient(patient);
        ap.setDoctor(doctor);
        ap.setDate(LocalDate.now());
        ap.setStatus("pending");
        ap.setReason(reason);
        appointmentReprository.save(ap);
        model.addAttribute("request sent");
        return "redirect:/patient/dashboard";


    }

}
