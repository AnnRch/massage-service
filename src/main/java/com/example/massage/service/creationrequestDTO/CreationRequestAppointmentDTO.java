package com.example.massage.service.creationrequestDTO;

import com.example.massage.service.model.enums.Status;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Builder
public class CreationRequestAppointmentDTO {
    private String dateDTO;
    private String timeDTO;
    private Long salonID;
    private String masterEmail;
    private Long massageID;
    private String clientEmail;
    private String adminEmail;
    private Long cabinetID;
    private Integer totalAmount;
}
