package com.example.massage.service.model;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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

    @NotBlank
    private String method;

    @Pattern(regexp = "^\\d+$", message = "Must contain digits only")
    private Integer amount;

    @Pattern(
            regexp = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$",
            message = "Date must be in format yyyy-MM-dd"
    )
    private LocalDate date;

    @Pattern(
            regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$",
            message = "Time must be in format HH:mm (24-hour)"
    )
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
