package com.example.massage.service.model;

import com.example.massage.service.model.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
//@SuperBuilder(toBuilder = true)
public class Client extends User{

    private String notes;

    @OneToMany(mappedBy = "client", cascade = {PERSIST, MERGE}, orphanRemoval = true)
    private List<Appointment> appointments;

    public Client(){}

    @Builder
    public Client(Long id, String name, String email, String password, String phone, Character gender, String notes,
                  Role role, List<Appointment> appointments
                  ){
        super(id, name, email, password, phone, gender, role);
        this.notes = notes;
        this.appointments = appointments == null ? new ArrayList<>(): new ArrayList<>(appointments);

    }
}
