package com.example.massage.service.model;

import com.example.massage.service.Application;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Entity
public class Massage {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;
    private String name;
    private Long duration;
    private Integer price;

    @ManyToMany(mappedBy = "massages")
    private List<Master> masters = new ArrayList<>();

    public Massage(){}

    @Builder
    public Massage(Long id, String name, Long duration, Integer price,
                   List<Master> masters){
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.masters = masters == null ? new ArrayList<>() : new ArrayList<>(masters);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Massage massage = (Massage) o;
        return Objects.equals(id, massage.id) && Objects.equals(name, massage.name) && Objects.equals(duration, massage.duration) && Objects.equals(price, massage.price) && Objects.equals(masters, massage.masters);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, duration, price, masters);
    }

    @Override
    public String toString() {
        return "Massage{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", masters=" + masters +
                '}';
    }
}
