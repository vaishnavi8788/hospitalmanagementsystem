package com.hospital.entity;

import javax.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="doctor_id", unique=true)
    private String doctorId;
    private String name;
    @Column(unique=true)
    private String email;
    private String specialization;
    private double consultationFee;
    private int experienceYears;
    private String status;
    // getters/setters omitted for brevity
}
