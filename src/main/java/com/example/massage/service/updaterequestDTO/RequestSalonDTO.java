package com.example.massage.service.updaterequestDTO;

import com.example.massage.service.model.Address;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Builder
public class RequestSalonDTO {
    private Long id;
    private String name;
    private Integer number;
    private String city;
    private String street;
    private String openTimeDTO;
    private String closedTimeDTO;
    private List<Long> cabinetsIDs;
    private List<Long> mastersIDs;
    private List<Long> appointmentsIDs;
}
