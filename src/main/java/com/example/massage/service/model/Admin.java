package com.example.massage.service.model;

import com.example.massage.service.model.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
@PrimaryKeyJoinColumn(name = "id", referencedColumnName = "id")
//@SuperBuilder(toBuilder = true)
public class Admin extends User{

//    @Pattern(
//            regexp = "^\\\\+?\\\\d{10,15}$",
//            message = "WhatsApp number must be 10–15 digits and can start with a +"
//    )
    private String whatsApp;

    @OneToMany(mappedBy = "admin", cascade = {PERSIST, MERGE}, orphanRemoval = true)
    private List<Appointment> appointments;

    public Admin(){}

    @Builder(builderMethodName = "adminBuilder")
    public Admin(Long id, String name, String email, String password, String phone, Character gender, String whatsApp,
                 Role role, List<Appointment> appointments
    ){
        super(id, name, email, password, phone, gender, role);
        this.whatsApp = whatsApp;
        this.appointments = appointments == null ? new ArrayList<>() : new ArrayList<>(appointments);
    }

}
