package com.example.massage.service.creationrequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class CreationRequestMassageDTO {
    private String name;
    private Long duration;
    private Integer price;

    public CreationRequestMassageDTO(){}

    @Builder CreationRequestMassageDTO(String name, Long duration, Integer price){
        this.name = name;
        this.duration = duration;
        this.price = price;
    }
}
