package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationRequestCabinetDTO;
import com.example.massage.service.model.Address;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface CabinetService {
    List<ResponseCabinetDTO> getAll();
    ResponseCabinetDTO getCabinetById(Long id);
    ResponseSalonDTO getSalonByCabinetId(Long id);
    List<ResponseCabinetDTO> getAllCabinetsBySalonId(Long id);
    List<ResponseCabinetDTO> getAllCabinetsByBedSize(String bedSize);
    List<ResponseCabinetDTO> getAllAvailableCabinets(LocalDateTime dateTime);

    ResponseCabinetDTO createCabinet(CreationRequestCabinetDTO cabinetDTO);
    ResponseCabinetDTO updateCabinetById(Long id, RequestCabinetDTO cabinetDTO);
    void deleteCabinetById(Long id);
}
