package com.example.massage.service.updaterequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class RequestCabinetDTO {
    private Long id;
    private Integer number;
    private String bedSize;
    private Long salonID;
    private List<Long> appointmentsIDs;
}
