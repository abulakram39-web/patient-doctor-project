package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.repository.DoctorReprository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DoctorDetailController {
    private DoctorReprository doctorReprository;

    public DoctorDetailController(DoctorReprository doctorReprository) {
        this.doctorReprository = doctorReprository;
    }
    @GetMapping("/doctor/detail")
    public String ShowDoctorDetail(@RequestParam("doctorId") Long doctorId, Model model){
        Doctor doctor=doctorReprository.findById(doctorId).orElseThrow();
        model.addAttribute("doctor",doctor);
        return "showdoctordetail";

    }
}
