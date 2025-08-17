package com.example.massage.service.model;

import com.example.massage.service.model.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
public class Master extends User{

    @ManyToMany(cascade = {PERSIST, MERGE})
    @JoinTable(name="master_massage",
            joinColumns = @JoinColumn(name="master_id"),
            inverseJoinColumns = @JoinColumn(name="massage_id")
    )
    private List<Massage> massages = new ArrayList<>();

    @ManyToMany(mappedBy = "masters", cascade = PERSIST)
//    @Valid
    private List<Salon> salons;

    @OneToMany(mappedBy = "master", cascade = {PERSIST, MERGE}, orphanRemoval = true)
    private List<Appointment> appointments;


    public Master(){}

    @Builder
    public Master(Long id, String name, String  email, String  password, String phone, Character gender,
                  Role role, List<Massage> massages, List<Salon> salons, List<Appointment> appointments
                  ){
        super(id, name, email, password, phone, gender, role);
        this.massages = massages == null ? new ArrayList<>() : new ArrayList<>(massages);
        this.salons = salons == null ? new ArrayList<>() : new ArrayList<>(salons);
        this.appointments = appointments == null ? new ArrayList<>(): new ArrayList<>(appointments);
    }

    public void addMassage(Massage massage){
        if(massage == null) return;
        if(!this.massages.contains(massage)){
            this.massages.add(massage);
            massage.getMasters().add(this);
        }
    }

    public void deleteMassage(Massage massage){
        if(massage == null) return;
        if(this.massages.contains(massage)){
            this.massages.remove(massage);
            massage.getMasters().remove(this);
        }
    }

    public void addAppointment(Appointment appointment){
        if(appointment == null) return;
        if(this.appointments.contains(appointment)) return;
        this.appointments.add(appointment);
         appointment.setMaster(this);

    }

    public void deleteAppointment(Appointment appointment){
        if(appointment == null) return;
        if(!this.appointments.contains(appointment)) return;
        this.appointments.remove(appointment);
        appointment.setMaster(null);
    }
}
