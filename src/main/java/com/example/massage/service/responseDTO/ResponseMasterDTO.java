package com.example.massage.service.responseDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ResponseMasterDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Character gender;
    private String role;
    private List<String> massagesNames;
    private List<String> salonsNames;
    private List<Long> appointmentsIDs;
}
