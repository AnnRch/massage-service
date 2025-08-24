package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.model.Address;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SalonService {
    List<ResponseSalonDTO> getAllSalons();
    Page<ResponseSalonDTO> getAll(int page, int size, String sortBy, String direction);

    ResponseSalonDTO getSalonById(Long id);
    List<ResponseCabinetDTO> getCabinetsBySalonId(Long id);
    ResponseCabinetDTO getCabinetById(Long id);
    List<ResponseMasterDTO> getMastersBySalonId(Long id);
    ResponseSalonDTO getSalonByAddress(Address address);
    List<ResponseSalonDTO> getAllSalonsByName(String name);

    ResponseSalonDTO createSalon(CreationSalonDTO salonDTO);

    ResponseSalonDTO updateSalonById(Long id, RequestSalonDTO salonDTO);
    ResponseSalonDTO addMasterToSalon(Long id, String email);
    ResponseSalonDTO addCabinetToSalon(Long id, RequestCabinetDTO cabinetDTO);
    ResponseSalonDTO addCabinetToSalon(Long salonId, Long cabinetId);
    ResponseSalonDTO deleteMasterFromSalon(Long id, String email);
    ResponseSalonDTO deleteCabinetFromSalon(Long id, Long cabinetId);

    void deleteSalonById(Long id);
}
