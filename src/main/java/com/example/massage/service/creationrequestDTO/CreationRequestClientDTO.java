package com.example.massage.service.creationrequestDTO;

import jakarta.persistence.GeneratedValue;
import lombok.Getter;

@Getter
public class CreationRequestClientDTO {
    private String name;
    private String email;
    private String password;
    private String phone;
    private Character gender;
}
