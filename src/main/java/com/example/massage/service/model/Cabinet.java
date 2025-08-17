package com.example.massage.service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
public class Cabinet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Pattern(
//            regexp = "^[0-9][A-Za-z0-9]*$",
//            message = "Cabinet number must start with a digit and contain only letters and digits"
//    )
    private Integer number;

    @NotBlank(message = "can't be blank")
    private String bedSize;

    @ManyToOne
    @JoinColumn(name="salon_id")
    private Salon salon;

    @OneToMany(mappedBy = "cabinet", cascade = {PERSIST, MERGE}, orphanRemoval = true)
    private List<Appointment> appointments;

    public Cabinet(){}

    @Builder
    public Cabinet(Long id, Integer number, String bedSize, Salon salon, List<Appointment> appointments){
        this.id = id;
        this.number = number;
        this.bedSize = bedSize;
        this.salon = salon;
        this.appointments = appointments == null ? new ArrayList<>() : new ArrayList<>(appointments);
    }
}
