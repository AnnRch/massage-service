package com.example.massage.service.responseDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ResponseCabinetDTO {
    private Long id;
    private Integer number;
    private String bedSize;
    private Long salonID;
    private List<Long> appointmentsIDs;
}
