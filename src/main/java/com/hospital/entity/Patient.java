package com.hospital.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="patient_id", unique=true)
    private String patientId;
    private String name;
    @Column(unique=true)
    private String email;
    @Column(unique=true, length=10)
    private String contact;
    @Column(name="password_hash")
    private String passwordHash;
    private String salt;
    @Column(name="registration_date")
    private LocalDateTime registrationDate;
    private String status;
    private int failedLoginCount;
    private LocalDateTime lastLogin;
    // getters/setters omitted for brevity (add in IDE)
}
