package com.hospital.hospital.appoinment.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "patient")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private Integer age;
    private String gender;
    private String Contact;
    private String email;
    private String bloodgroup;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Patient(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }



    public Patient(Integer age, List<Appointment> appointments, String contact,
                   String gender, Long id, String name, String email, String bloodgroup ) {
        this.age = age;
        this.appointments = appointments;
        Contact = contact;
        this.gender = gender;
        this.id = id;
        this.name = name;
        this.email=email;
        this.bloodgroup=bloodgroup;

    }

    public Patient() {
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public String getContact() {
        return Contact;
    }

    public void setContact(String contact) {
        Contact = contact;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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

    public String getBloodgroup() {
        return bloodgroup;
    }

    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

