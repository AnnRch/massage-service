package com.example.massage.service.model;

import jakarta.persistence.*;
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
    private Integer number;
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
