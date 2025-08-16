package com.example.massage.service.responseDTO;

import com.example.massage.service.model.Address;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Builder
public class ResponseSalonDTO {
    private Long id;
    private String name;
    private String city;
    private String street;
    private String number;
    private String openTimeDTO;
    private String closedTimeDTO;
    private List<Long> cabinetsIDs;
    private List<String> mastersNames;
    private List<Long> appointmentsIDs;
}
