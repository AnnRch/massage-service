package com.example.massage.service.updaterequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Builder
public class RequestPaymentDTO {
    private Long id;
    private String method;
    private Integer amount;
    private LocalDate date;
    private LocalTime time;
    private Long appointmentId;
}
