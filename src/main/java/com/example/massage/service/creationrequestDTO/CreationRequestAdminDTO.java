package com.example.massage.service.creationrequestDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CreationRequestAdminDTO {
    private String name;
    private String email;
    private String password;
    private String phone;
    private Character gender;
    private String whatsApp;
}
