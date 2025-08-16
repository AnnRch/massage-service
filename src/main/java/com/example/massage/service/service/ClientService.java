package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationRequestClientDTO;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.updaterequestDTO.RequestClientDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ClientService {
    List<ResponseClientDTO> getAllClients();
    ResponseClientDTO getClientByEmail(String email);
    ResponseClientDTO getClientByPhone(String phone);

    ResponseClientDTO createClient(CreationRequestClientDTO clientDTO);
    ResponseClientDTO updateClientByEmail(String email, RequestClientDTO clientDTO);
    ResponseClientDTO updateClientByPhone(String phone, RequestClientDTO clientDTO);
    ResponseClientDTO partialUpdate(String email, Map<String, Object> updates);

    boolean deleteClientByEmail(String email);
    boolean deleteClientByPhone(String phone);

}
