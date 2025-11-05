package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.model.Doctor;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class patientconcernController {
    private AppointmentReprository appointmentReprository;

    public patientconcernController(AppointmentReprository appointmentReprository) {
        this.appointmentReprository = appointmentReprository;
    }
    @GetMapping("/concern/page")
    public String ShowAppointmentForm(@RequestParam("appointmentId") Long appointmentId,Model model){
        Appointment appointment=appointmentReprository.findById(appointmentId).orElseThrow(null);
        model.addAttribute("appointment",appointment);
        return "concern";
    }

    @PostMapping("/concern/save")
    public String ConcernForm(@RequestParam("appointmentId") Long appointmentId, @RequestParam("concern") String concern){

        Appointment appointment=appointmentReprository.findById(appointmentId).orElseThrow();

        appointment.setConcern(concern);
        appointmentReprository.save(appointment);

        return "redirect:/patient/dashboard";

    }
}
