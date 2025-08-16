package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.responseDTO.ResponseAdminDTO;
import com.example.massage.service.updaterequestDTO.RequestAdminDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface AdminService {
    List<ResponseAdminDTO> getAllAdmins();
    ResponseAdminDTO getAdminByEmail(String email);

    ResponseAdminDTO createAdmin(CreationRequestAdminDTO adminDTO);

    ResponseAdminDTO updateAdminByEmail(String email, RequestAdminDTO adminDTO);
    ResponseAdminDTO partialUpdateByEmail(String email, Map<String, Object> updates);
    boolean deleteAdminByEmail(String email);
}
