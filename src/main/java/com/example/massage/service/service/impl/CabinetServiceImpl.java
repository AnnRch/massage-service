package com.example.massage.service.service.impl;

import com.example.massage.service.creationrequestDTO.CreationRequestCabinetDTO;
import com.example.massage.service.mappers.CabinetMapper;
import com.example.massage.service.mappers.SalonMapper;
import com.example.massage.service.model.Address;
import com.example.massage.service.model.Cabinet;
import com.example.massage.service.model.Salon;
import com.example.massage.service.repo.CabinetRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.CabinetService;
import com.example.massage.service.service.SalonService;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class CabinetServiceImpl implements CabinetService {

    private final CabinetRepository cabinetRepository;
    private final SalonRepository salonRepository;
    private final CabinetMapper cabinetMapper;
    private final SalonMapper salonMapper;


    @Override
    public List<ResponseCabinetDTO> getAll() {
        return cabinetRepository.findAll().stream()
                .map(cabinetMapper::cabinetToResponseCabinetDTO)
                .toList();
    }

    @Override
    public ResponseCabinetDTO getCabinetById(Long id) {
        return cabinetMapper.cabinetToResponseCabinetDTO(cabinetRepository.findById(id).orElse(null));
    }

    @Override
    public ResponseSalonDTO getSalonByCabinetId(Long id) {
        if(id == null)
            return null;

        Cabinet cabinet = cabinetRepository.findById(id).orElse(null);

        if(cabinet == null)
            return null;

        return salonMapper.salonToResponseSalonDTO(cabinet.getSalon());

    }

    @Override
    public List<ResponseCabinetDTO> getAllCabinetsBySalonId(Long id) {
        Salon salon = salonRepository.findById(id).orElse(null);
        return salon == null
                ? null
                : salon.getCabinets().stream()
                .map(cabinetMapper::cabinetToResponseCabinetDTO)
                .toList();
    }

    @Override
    public List<ResponseCabinetDTO> getAllCabinetsByBedSize(String bedSize) {
        return List.of();
    }

    @Override
    public List<ResponseCabinetDTO> getAllAvailableCabinets(LocalDateTime dateTime) {
        return List.of();
    }

    @Override
    public ResponseCabinetDTO createCabinet(CreationRequestCabinetDTO cabinetDTO) {
        if(cabinetDTO == null)
             return null;
        Cabinet cabinet = Cabinet.builder()
                .number(cabinetDTO.getNumber())
                .bedSize(cabinetDTO.getBedSize())
                .build();
        return cabinetMapper.cabinetToResponseCabinetDTO(cabinetRepository.save(cabinet));
    }

    @Override
    public ResponseCabinetDTO updateCabinetById(Long id, RequestCabinetDTO cabinetDTO) {
        if(id == null || cabinetDTO == null)
            return null;

        Cabinet cabinet = cabinetRepository.findById(id).orElse(null);

        if(cabinet == null)
            return null;

        if(cabinetDTO.getBedSize() != null){
            cabinet.setBedSize(cabinetDTO.getBedSize());
        }

        if(cabinetDTO.getNumber() != null){
            cabinet.setNumber(cabinetDTO.getNumber());
        }

        return cabinetMapper.cabinetToResponseCabinetDTO(cabinetRepository.save(cabinet));
    }

    @Override
    public void deleteCabinetById(Long id) {
        if(id == null)
            throw  new NullPointerException("provided id is null");

        Cabinet cabinet = cabinetRepository.findById(id).orElse(null);

        if(cabinet == null)
            throw new NoSuchElementException("no cabinet was found");

        cabinetRepository.deleteById(id);
    }
}
