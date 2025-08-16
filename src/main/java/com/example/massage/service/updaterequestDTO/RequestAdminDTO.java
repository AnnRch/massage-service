package com.example.massage.service.updaterequestDTO;

import lombok.Getter;

import java.util.List;

@Getter
public class RequestAdminDTO {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String whatsApp;
    private List<Long> appointmentsIDs;
}
