package com.example.massage.service.model;

import com.example.massage.service.Application;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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

    @NotBlank(message = "massage must have a name")
    private String name;

//    @Pattern(
//            regexp = "^(00:(2[0-9]|[3-5][0-9])|01:[0-5][0-9]|02:00)$",
//            message = "Duration must be between 20 minutes and 2 hours (format HH:mm)"
//    )
    private Long duration;

//    @Pattern(regexp = "^(5[0-9]|[6-9][0-9]|\\d{3,})$", message = "Number must be 50 or greater")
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
