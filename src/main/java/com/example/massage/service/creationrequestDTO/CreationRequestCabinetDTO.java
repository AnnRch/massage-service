package com.example.massage.service.creationrequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CreationRequestCabinetDTO {
    private Integer number;
    private String bedSize;
    private Long salonID;
}
