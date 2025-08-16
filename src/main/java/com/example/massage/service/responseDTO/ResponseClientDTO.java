package com.example.massage.service.responseDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ResponseClientDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Character gender;
    private String role;
    private String notes;
    private List<Long> appointmentsIDs;
}
