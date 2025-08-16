package com.example.massage.service.service.impl;

import com.example.massage.service.creationrequestDTO.CreationRequestClientDTO;
import com.example.massage.service.mappers.ClientMapper;
import com.example.massage.service.model.Client;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.ClientRepository;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.service.ClientService;
import com.example.massage.service.updaterequestDTO.RequestClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public List<ResponseClientDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(clientMapper::clientToResponseClientDTO)
                .toList();
    }

    @Override
    public ResponseClientDTO getClientByEmail(String email) {
        return clientMapper.clientToResponseClientDTO(clientRepository.findByEmail(email));
    }

    @Override
    public ResponseClientDTO getClientByPhone(String phone) {
        return clientMapper.clientToResponseClientDTO(clientRepository.findByPhone(phone));
    }

    @Override
    public ResponseClientDTO createClient(CreationRequestClientDTO clientDTO) {
        if(clientDTO != null){
            Client existingClient = clientRepository.findByEmail(clientDTO.getEmail());
            if(existingClient == null){
                existingClient = Client.builder()
                        .name(clientDTO.getName())
                        .email(clientDTO.getEmail())
                        .password(passwordEncoder.encode(clientDTO.getPassword()))
                        .gender(clientDTO.getGender())
                        .phone(clientDTO.getPhone())
                        .role(Role.USER)
                        .build();

                return clientMapper.clientToResponseClientDTO(clientRepository.save(existingClient));
            }
        }
        return null;
    }

    @Override
    public ResponseClientDTO updateClientByEmail(String email, RequestClientDTO clientDTO) {
        if(clientDTO != null){
            Client existingClient = clientRepository.findByEmail(email);
            if(existingClient != null){
                existingClient.setEmail(clientDTO.getEmail());
                existingClient.setNotes(clientDTO.getNotes());
                existingClient.setName(clientDTO.getName());
                existingClient.setPassword(clientDTO.getPassword());
                existingClient.setPhone(clientDTO.getPhone());

                return clientMapper.clientToResponseClientDTO(clientRepository.save(existingClient));
            }
        }
        return null;
    }

    @Override
    public ResponseClientDTO updateClientByPhone(String phone, RequestClientDTO clientDTO) {

        if(clientDTO != null){
            Client existingClient = clientRepository.findByPhone(phone);
            if(existingClient != null){
                existingClient.setEmail(clientDTO.getEmail());
                existingClient.setNotes(clientDTO.getNotes());
                existingClient.setName(clientDTO.getName());
                existingClient.setPassword(clientDTO.getPassword());
                existingClient.setPhone(clientDTO.getPhone());

                return clientMapper.clientToResponseClientDTO(clientRepository.save(existingClient));
            }
        }
        return null;
    }

    @Override
    public ResponseClientDTO partialUpdate(String email, Map<String, Object> updates) {
        Client currentClient = clientRepository.findByEmail(email);
        if(currentClient != null){
            updates.forEach((key, value) -> {
                switch(key){
                    case "name" -> currentClient.setName((String) value);
                    case "email" -> currentClient.setEmail((String) value);
                    case "password" -> currentClient.setPassword((String) value);
                    case "phone" -> currentClient.setPhone((String) value);
                    case "notes" -> currentClient.setNotes((String) value);
                }
            });

            return clientMapper.clientToResponseClientDTO(clientRepository.save(currentClient));
        }
        return null;
    }

    @Override
    public boolean deleteClientByEmail(String email) {
        if(email != null){
            Client existingClient = clientRepository.findByEmail(email);
            if(existingClient != null){
                clientRepository.deleteById(existingClient.getId());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteClientByPhone(String phone) {
        if(phone != null){
            Client existingClient = clientRepository.findByPhone(phone);
            if(existingClient != null){
                clientRepository.deleteById(existingClient.getId());
                return true;
            }
        }
        return false;
    }
}
