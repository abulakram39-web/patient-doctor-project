package com.hospital.hospital.appoinment.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    private String qualification;
    private String experience;
    private String contact;
    private String email;
    private String clinicname;
    private String clinicaddress;
    private String gender;



    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Doctor(List<Appointment> appointments, String clinicaddress, String clinicname, String contact,
                  String email, String experience, String gender, Long id, String name,
                  String qualification, String specialization, User user) {
        this.appointments = appointments;
        this.clinicaddress = clinicaddress;
        this.clinicname = clinicname;
        this.contact = contact;
        this.email = email;
        this.experience = experience;
        this.gender = gender;
        this.id = id;
        this.name = name;
        this.qualification = qualification;
        this.specialization = specialization;
        this.user = user;
    }

    public Doctor(List<Appointment> appointments, Long id, String name, String specialization, User user) {
        this.appointments = appointments;
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.user=user;

    }

    public Doctor() {
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }





    public String getClinicaddress() {
        return clinicaddress;
    }

    public void setClinicaddress(String clinicaddress) {
        this.clinicaddress = clinicaddress;
    }

    public String getClinicname() {
        return clinicname;
    }

    public void setClinicname(String clinicname) {
        this.clinicname = clinicname;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}

