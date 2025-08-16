package com.example.massage.service.model;


import com.example.massage.service.model.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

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

    private LocalDate date;
    private LocalTime time;

    @ManyToOne
    @JoinColumn(name = "salon_id", referencedColumnName = "id")
    private Salon salon;

    @ManyToOne
    @JoinColumn(name="master_id", referencedColumnName = "id")
    private Master master;

    @ManyToOne
    @JoinColumn(name = "massage_id", referencedColumnName = "id")
    private Massage massage;

    @ManyToOne
    @JoinColumn(name="client_id",referencedColumnName = "id")
    private Client client;

    @ManyToOne
    @JoinColumn(name="cabinet_id", referencedColumnName = "id")
    private Cabinet cabinet;

    @ManyToOne
    @JoinColumn(name="admin_id", referencedColumnName = "id")
    private Admin admin;

    @Enumerated(EnumType.STRING)
    private Status status;
    private Integer totalAmount;

    @OneToMany(mappedBy = "appointment", cascade = {PERSIST, MERGE}, orphanRemoval = true)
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
        this.totalAmount = massage.getPrice();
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
