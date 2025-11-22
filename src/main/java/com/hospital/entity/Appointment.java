package com.hospital.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointment")
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="appointment_id", unique=true)
    private String appointmentId;
    @ManyToOne @JoinColumn(name="patient_id") private Patient patient;
    @ManyToOne @JoinColumn(name="doctor_id") private Doctor doctor;
    private LocalDateTime slotDateTime;
    private String status;
    private boolean feesPaid;
    private double feeAmount;
    private LocalDateTime createdOn;
    // getters/setters omitted for brevity
}
