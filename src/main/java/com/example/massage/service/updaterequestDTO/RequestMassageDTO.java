package com.example.massage.service.updaterequestDTO;


import jakarta.annotation.Nullable;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class RequestMassageDTO {
    private Long id;
    private String name;
    private Long duration;
    private Integer price;

    @Nullable
    private List<Long> mastersIDs;

    private List<Long> appointmentsIDs;

    public RequestMassageDTO(){}

    @Builder
    public RequestMassageDTO(Long id, String name, Long duration, Integer price, List<Long> mastersIDs){
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.mastersIDs = new ArrayList<>(mastersIDs);
    }
}
