package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.model.Patient;
//import com.hospital.hospital.appoinment.service.doctordetailService;
import com.hospital.hospital.appoinment.service.patientdetailsService;
import com.hospital.hospital.appoinment.service.registerservice;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private registerservice registerService;
    private patientdetailsService patientdetailsService;
//    private doctordetailService doctordetailService;

    public AuthController(registerservice registerService, patientdetailsService patientdetailsService) {
        this.registerService = registerService;
        this.patientdetailsService=patientdetailsService;
//        this.doctordetailService=doctordetailService;
    }

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }
    @GetMapping("/register")
    public String shoeRegisterPage(){
        return "register";
    }

    @PostMapping("/register-page")
    public String registerPage(@RequestParam String username,@RequestParam String password,@RequestParam String role){
        registerService.registerDoctor(username,password,role);
        return "login";
    }
    @GetMapping("/register-patient")
    public String showPatientRegisterPage(Model model){
        model.addAttribute("patient",new Patient());
        return "patient-register-page";
    }


    @GetMapping("/register-doctor")
    public String showDoctorRegisterPage(Model model){
        model.addAttribute("doctor",new Doctor());
        return "doctor-register-page";
    }


    @PostMapping("/logout")
    public String logoutPage(){
        return "logout";
    }

}









