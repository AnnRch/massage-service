package com.example.massage.service.model;


import com.example.massage.service.model.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Pattern(
//            regexp = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$",
//            message = "Date must be in format yyyy-MM-dd"
//    )
    private LocalDate date;


//    @Pattern(
//            regexp = "^([01]\\d|2[0-3]):([0-5]\\d)$",
//            message = "Time must be in format HH:mm (24-hour)"
//    )
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "salon_id", referencedColumnName = "id")
    private Salon salon;

    @ManyToOne
    @JoinColumn(name="master_id", referencedColumnName = "id")
//    @Valid
    private Master master;

    @ManyToOne
    @JoinColumn(name = "massage_id", referencedColumnName = "id")
//    @Valid
    private Massage massage;

    @ManyToOne
    @JoinColumn(name="client_id",referencedColumnName = "id")
//    @Valid
    private Client client;

    @ManyToOne
    @JoinColumn(name="cabinet_id", referencedColumnName = "id")
//    @Valid
    private Cabinet cabinet;

    @ManyToOne
    @JoinColumn(name="admin_id", referencedColumnName = "id")
//    @Valid
    private Admin admin;

    @Enumerated(EnumType.STRING)
    private Status status;
    private Integer totalAmount;

    @OneToMany(mappedBy = "appointment", cascade = {PERSIST, MERGE}, orphanRemoval = true)
//    @Valid
    private List<Payment> payments;

    public void addPayment(Payment payment){
        if(payment == null) return;
        this.payments.add(payment);
        payment.setAppointment(this);
    }

    public Appointment(){}

    @Builder
    public Appointment(Long id, LocalDate date, LocalTime time, Master master, Salon salon,
                       Massage massage, Cabinet cabinet, Client client, Admin admin,
                       Integer totalAmount,
                       List<Payment> payments){
        this.id = id;
        this.date = date;
        this.massage = massage;
        this.master = master;
        this.salon = salon;
        this. cabinet = cabinet;
        this.client = client;
        this.admin = admin;
        this.time = time;
        this.totalAmount = totalAmount;
        this.status = totalAmount.equals(massage.getPrice())
                      ? Status.CONFIRMED
                      : totalAmount.equals(massage.getPrice() / 2)
                        ? Status.BOOKED
                        : Status.AVAILABLE;
        this.payments = payments == null ? new ArrayList<>() : new ArrayList<>(payments);
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", date=" + date +
                ", time=" + time +
                ", salon=" + salon +
                ", master=" + master +
                ", massage=" + massage +
                ", client=" + client +
                ", cabinet=" + cabinet +
                ", admin=" + admin +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                ", payments=" + payments +
                '}';
    }
}
