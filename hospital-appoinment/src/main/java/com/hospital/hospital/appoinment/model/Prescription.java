package com.hospital.hospital.appoinment.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String medicine;
    private String notes;
    @OneToOne
    @JoinColumn(name = "Appointment-id")
    private Appointment appointment;

    public Prescription(Appointment appointment, Long id, String medicine, String notes) {
        this.appointment = appointment;
        this.id = id;
        this.medicine = medicine;
        this.notes = notes;
    }

    public Prescription() {
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicine() {
        return medicine;
    }

    public void setMedicine(String medicine) {
        this.medicine = medicine;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
