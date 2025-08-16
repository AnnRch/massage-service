package com.example.massage.service.updaterequestDTO;

import lombok.Getter;

import java.util.List;

@Getter
public class RequestClientDTO {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private Character gender;
    private String notes;
    private List<Long> appointmentsIDs;
}
