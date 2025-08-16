package com.example.massage.service.model;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String method;
    private Integer amount;
    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name="appointment_id")
    private Appointment appointment;

    public Payment(){}

    @Builder
    public Payment(Long id, String method, Integer amount, LocalDate date, LocalTime time,
                   Appointment appointment
    ){
        this.id = id;
        this.method = method;
        this.amount = amount;
        this.date = date;
        this.time = time;
        this.appointment = appointment;
    }
}
