package com.example.massage.service.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;

@Getter
@Setter
@Entity
public class Salon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalTime openTime;
    private LocalTime closedTime;

    @Embedded
//    @Valid
    private Address address;

    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<Cabinet> cabinets;

    @OneToMany(mappedBy = "salon", cascade = {PERSIST, MERGE}, orphanRemoval = true)
    private List<Appointment> appointments;

    @ManyToMany
    @JoinTable(name="salon_master",
            joinColumns = @JoinColumn(name="salon_id"),
            inverseJoinColumns = @JoinColumn(name="master_id")
    )
    private List<Master> masters;


    public Salon(){}

    @Builder
    public Salon(Long id, String name, Address address, LocalTime openTime, LocalTime closedTime,
                    List<Cabinet> cabinets,
                    List<Master> masters, List<Appointment> appointments
                 ){
        this.id = id;
        this.name = name;
        this.address = address;
        this.openTime = openTime;
        this.closedTime = closedTime;
        this.cabinets = cabinets == null ? new ArrayList<>() : new ArrayList<>(cabinets);
        this.masters = masters == null ? new ArrayList<>() : new ArrayList<>(masters);
        this.appointments = appointments == null ? new ArrayList<>(): new ArrayList<>(appointments);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Salon salon = (Salon) o;
        return Objects.equals(id, salon.id) && Objects.equals(name, salon.name) && Objects.equals(address, salon.address) && Objects.equals(cabinets, salon.cabinets) && Objects.equals(masters, salon.masters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, address, cabinets, masters);
    }


    public void addMaster(Master master){
        if(master == null) return;
        if(!this.masters.contains(master)) {
            this.masters.add(master);
            master.getSalons().add(this);
        }
    }

    public void deleteMaster(Master master){
        if(master == null) return;
        if(this.masters.contains(master)) {
            this.masters.remove(master);
            master.getSalons().remove(this);
        }
    }

    public void addCabinet(Cabinet cabinet){
        if(cabinet == null ) return;
        if(!this.cabinets.contains(cabinet)){
            this.cabinets.add(cabinet);
            cabinet.setSalon(this);
        }
    }

    public void deleteCabinet(Cabinet cabinet){
        if(cabinet == null) return;
        if(this.cabinets.contains(cabinet)){
            this.cabinets.remove(cabinet);
            cabinet.setSalon(null);
        }
    }

}
