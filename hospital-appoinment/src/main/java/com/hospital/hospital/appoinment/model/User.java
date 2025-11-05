package com.hospital.hospital.appoinment.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String role;
    @OneToOne(mappedBy = "user")
    private Doctor doctor;

    public User() {
    }

    public User(Long id, String password, String role, String username) {
        this.id = id;
        this.password = password;
        this.role = role;
        this.username = username;
    }



    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
