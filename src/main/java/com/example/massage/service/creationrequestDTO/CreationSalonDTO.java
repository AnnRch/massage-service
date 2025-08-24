package com.example.massage.service.creationrequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Builder
public class CreationSalonDTO {
    private String name;
    private Integer number;
    private String city;
    private String street;
    private LocalTime openTime;
    private LocalTime closedTime;
}
