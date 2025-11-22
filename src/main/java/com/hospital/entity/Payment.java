package com.hospital.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="payment_id", unique=true)
    private String paymentId;
    @OneToOne @JoinColumn(name="appointment_id") private Appointment appointment;
    private double amount;
    private LocalDateTime paymentDate;
    // getters/setters omitted for brevity
}
