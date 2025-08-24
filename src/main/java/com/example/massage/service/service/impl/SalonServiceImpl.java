package com.example.massage.service.service.impl;

import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.mappers.CabinetMapper;
import com.example.massage.service.mappers.MasterMapper;
import com.example.massage.service.mappers.SalonMapper;
import com.example.massage.service.model.Address;
import com.example.massage.service.model.Cabinet;
import com.example.massage.service.model.Master;
import com.example.massage.service.model.Salon;
import com.example.massage.service.repo.CabinetRepository;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseAppointmentDTO;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.SalonService;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;
    private final CabinetRepository cabinetRepository;
    private final MasterRepository masterRepository;
    private final SalonMapper salonMapper;
    private final CabinetMapper cabinetMapper;
    private final MasterMapper masterMapper;

    @Override
    public List<ResponseSalonDTO> getAllSalons() {
        return salonRepository.findAll().stream()
                .map(salonMapper::salonToResponseSalonDTO)
                .toList();
    }

    @Override
    public Page<ResponseSalonDTO> getAll(int page, int size, String sortBy, String direction) {

        Sort sort = Sort.by(direction.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC, sortBy
        );

        Pageable pageable = PageRequest.of(page, size, sort);
        System.out.println(convertListToPage(getAllSalons(), pageable));
        return convertListToPage(getAllSalons(), pageable);
    }

    private Page<ResponseSalonDTO> convertListToPage(List<ResponseSalonDTO> list, Pageable pageable){
        Comparator<ResponseSalonDTO> comparator = getResponseSalonDTOComparator(pageable.getSort());

        if(comparator != null){
            list = list.stream().sorted(comparator).toList();
        }

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), list.size());
        List<ResponseSalonDTO> subList = list.subList(start, end);

        return new PageImpl<>(subList, pageable, list.size());
    }

    private Comparator<ResponseSalonDTO> getResponseSalonDTOComparator(Sort sort){
        Comparator<ResponseSalonDTO> comparator = null;

        for(Sort.Order order : sort){
            Comparator<ResponseSalonDTO> fieldComparator = switch(order.getProperty()){
                case "id" -> Comparator.comparing(ResponseSalonDTO::getId);
                case "name" -> Comparator.comparing(ResponseSalonDTO::getName);
                case "city" -> Comparator.comparing(ResponseSalonDTO::getCity);
                case "street" -> Comparator.comparing(ResponseSalonDTO::getStreet);
                case "number" -> Comparator.comparing(ResponseSalonDTO::getNumber);
                case "openTimeDTO" -> Comparator.comparing(ResponseSalonDTO::getOpenTimeDTO);
                case "closedTimeDTO" -> Comparator.comparing(ResponseSalonDTO::getClosedTimeDTO);
                default ->  null;
            };

            if(fieldComparator != null && order.getDirection() == Sort.Direction.DESC){
                fieldComparator = fieldComparator.reversed();
            }

            if(comparator == null){
                comparator = fieldComparator;
            }
            else if(fieldComparator != null){
                comparator = comparator.thenComparing(fieldComparator);
            }
        }
        return comparator;
    }


    @Override
    public ResponseSalonDTO getSalonById(Long id) {
        if(id == null)
            return null;
        Salon salon = salonRepository.findById(id).orElse(null);

        if(salon == null)
            return null;

        return salonMapper.salonToResponseSalonDTO(salon);
    }

    @Override
    public List<ResponseCabinetDTO> getCabinetsBySalonId(Long id) {

        Salon salonById = salonRepository.findById(id).orElse(null);

        if(salonById == null)
            return null;

        return salonById.getCabinets().stream()
                .map(cabinetMapper::cabinetToResponseCabinetDTO)
                .toList();
    }

    @Override
    public ResponseCabinetDTO getCabinetById(Long id) {
        return cabinetMapper.cabinetToResponseCabinetDTO(
                cabinetRepository.findById(id)
                        .orElse(null)
        );
    }

    @Override
    public List<ResponseMasterDTO> getMastersBySalonId(Long id) {

        Salon salonById = salonRepository.findById(id).orElse(null);

        if(salonById == null)
            return null;

        return salonById.getMasters().stream()
                .map(masterMapper::masterToResponseMasterDTO)
                .toList();
    }

    @Override
    public ResponseSalonDTO getSalonByAddress(Address address) {
        return null;
    }

    @Override
    public List<ResponseSalonDTO> getAllSalonsByName(String name) {
        return salonRepository.findAll().stream()
                .filter(salon -> salon.getName().toLowerCase()
                        .contains(name.toLowerCase().trim()))
                .map(salonMapper::salonToResponseSalonDTO)
                .toList();
    }

    @Override
    public ResponseSalonDTO createSalon(CreationSalonDTO salonDTO) {
        if(salonDTO == null)
         return null;

        Salon salon = Salon.builder()
                .address(
                        Address.builder()
                                .city(salonDTO.getCity())
                                .number(salonDTO.getNumber())
                                .street(salonDTO.getStreet())
                                .build())
                .name(salonDTO.getName())
                .openTime(salonDTO.getOpenTime())
                .closedTime(salonDTO.getClosedTime())
                .build();

        return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
    }

    @Override
    public ResponseSalonDTO updateSalonById(Long id, RequestSalonDTO salonDTO) {
        if(id == null || salonDTO == null)
            return null;

        Salon salon = salonRepository.findById(id).orElse(null);
        if(salon == null)
            return null;

       Address address = Address.builder()
               .number(salonDTO.getNumber())
               .street(salonDTO.getStreet())
               .city(salonDTO.getCity())
               .build();

       if(address != null){
           salon.setAddress(address);
       }

       if(salonDTO.getName() != null){
           salon.setName(salon.getName());
       }

       return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
    }

    @Override
    public ResponseSalonDTO addMasterToSalon(Long id, String email) {
        if (id == null || email == null)
            return null;

        Salon salon = salonRepository.findById(id).orElse(null);
        Master master =masterRepository.findByEmail(email);

        if(salon != null && master != null){
            salon.addMaster(master);
            return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
        }

        return null;
    }

    @Override
    public ResponseSalonDTO addCabinetToSalon(Long id, RequestCabinetDTO cabinetDTO) {

        if(id == null || cabinetDTO == null)
            return null;

        Salon salon = salonRepository.findById(id).orElse(null);

        if(salon != null){
            Cabinet cabinet = cabinetMapper.requestCabinetDTOToCabinet(cabinetDTO);
            salon.addCabinet(cabinet);
            return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
        }

        return null;
    }

    @Override
    public ResponseSalonDTO addCabinetToSalon(Long salonId, Long cabinetId) {

        if(salonId == null || cabinetId == null)
            return null;

        Salon salon = salonRepository.findById(salonId).orElse(null);
        Cabinet cabinet = cabinetRepository.findById(cabinetId).orElse(null);

        if(salon != null && cabinet != null){
            salon.addCabinet(cabinet);
            return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
        }

        return null;
    }

    @Override
    public ResponseSalonDTO deleteMasterFromSalon(Long id, String email) {
        if(id == null || email == null)
            return null;
        Salon salon = salonRepository.findById(id).orElse(null);
        Master master = masterRepository.findByEmail(email);

        if(salon == null || master == null)
            return null;

        salon.deleteMaster(master);
        return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
    }

    @Override
    public ResponseSalonDTO deleteCabinetFromSalon(Long id, Long cabinetId) {
        if(id == null || cabinetId == null)
            return null;
        Salon salon = salonRepository.findById(id).orElse(null);
        Cabinet cabinet = cabinetRepository.findById(cabinetId).orElse(null);

        if(salon == null || cabinet == null)
            return null;

        salon.deleteCabinet(cabinet);
        return salonMapper.salonToResponseSalonDTO(salonRepository.save(salon));
    }


    @Override
    public void deleteSalonById(Long id) {
        if(id == null)
            throw  new NullPointerException("id is null");

        Salon salon = salonRepository.findById(id).orElse(null);
        if(salon == null)
            throw  new NoSuchElementException("salon not found");

        salonRepository.deleteById(id);

        if(salonRepository.findById(id).isPresent())
            throw new RuntimeException("error has occurred while deleting");
    }
}
