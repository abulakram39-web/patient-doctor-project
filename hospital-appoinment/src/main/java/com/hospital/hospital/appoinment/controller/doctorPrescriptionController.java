package com.hospital.hospital.appoinment.controller;

import com.hospital.hospital.appoinment.model.Appointment;
import com.hospital.hospital.appoinment.repository.AppointmentReprository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class doctorPrescriptionController {
    private AppointmentReprository appointmentReprository;

    public doctorPrescriptionController(AppointmentReprository appointmentReprository) {
        this.appointmentReprository = appointmentReprository;
    }
    @GetMapping("/prescription/page")
    public String showPrescriptionForm(@RequestParam("appointmentId") Long appointmentId, Model model){
        Appointment appointment=appointmentReprository.findById(appointmentId).orElseThrow(null);
        model.addAttribute("appointment",appointment);
        return "prescription";
    }
    @PostMapping("/prescription/save")
    public String prescriptionForm(@RequestParam("appointmentId") Long appointmentId, @RequestParam("prescription") String prescription) {

        Appointment appointment = appointmentReprository.findById(appointmentId).orElseThrow();

        appointment.setPrescription(prescription);
        appointmentReprository.save(appointment);

        return "redirect:/doctor/dashboard";
    }
}
