package com.example.massage.service.updaterequestDTO;

import lombok.Getter;

import java.util.List;

@Getter
public class RequestMasterDTO {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private Character gender;
    private List<Long> massagesIDs;
    private List<Long> mastersIDs;
    private List<Long> appointmentsIDs;
}
