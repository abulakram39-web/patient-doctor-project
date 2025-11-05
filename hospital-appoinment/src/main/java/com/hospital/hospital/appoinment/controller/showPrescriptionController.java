package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class showPrescriptionController {

    private AppointmentReprository appointmentReprository;

    public showPrescriptionController(AppointmentReprository appointmentReprository) {
        this.appointmentReprository = appointmentReprository;
    }
    @GetMapping("/show-prescription/page")
    public String showPrescriptionForm(@RequestParam("appointmentId") Long appointmentId, Model model){
        Appointment appointment=appointmentReprository.findById(appointmentId).orElseThrow(null);
        model.addAttribute("appointment",appointment);
        return "showprescription";
    }


}
