package com.example.massage.service.responseDTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ResponseAdminDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String whatsApp;
    private String role;
    private List<Long> appointmentsIDs;
}
