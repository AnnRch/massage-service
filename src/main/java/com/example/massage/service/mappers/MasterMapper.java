package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationMasterDTO;
import com.example.massage.service.model.*;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.repo.MassageRepository;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import com.example.massage.service.updaterequestDTO.RequestMasterDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public abstract class MasterMapper {

    @Autowired
    private MassageRepository massageRepository;

    @Autowired
    private SalonRepository salonRepository;

    @Autowired
    private MasterRepository masterRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


   public abstract Master creationRequestDTOToMaster(CreationMasterDTO masterDTO);
   public abstract CreationMasterDTO masterToCreationRequestMasterDTO(Master master);

//    @Mapping(source = "salonsNames", target = "salons")
   @Mapping(source = "massagesIDs", target = "massages")
   @Mapping(source = "appointmentsIDs", target = "appointments")
   public abstract Master requestMasterDTOToMaster(RequestMasterDTO masterDTO);

   @Mapping(source = "massages", target = "massagesIDs")
//   @Mapping(source = "salons", target = "salonsNames")
   @Mapping(source = "appointments", target = "appointmentsIDs")
   public abstract RequestMasterDTO masterToRequestMasterDTO(Master master);

//    @Mapping(source = "salonsNames", target = "salons")
    @Mapping(source = "massagesNames", target = "massages")
    @Mapping(source = "appointmentsIDs", target = "appointments")
    @Mapping(source = "role", target = "role")
    public  abstract Master responseMasterDTOToMaster(ResponseMasterDTO masterDTO);


    @Mapping(source = "massages", target = "massagesNames")
//    @Mapping(source = "salons", target = "salonsNames")
    @Mapping(source = "appointments", target = "appointmentsIDs")
    @Mapping(source = "role", target = "role")
    public abstract ResponseMasterDTO masterToResponseMasterDTO(Master master);


    protected String mapRoleToString(Role role){
        return role != null ? role.name() : null;
    }

    protected Role mapStringToRole(String role){
        return role != null ? Role.valueOf(role) : null;
    }

    protected List<RequestMassageDTO> mapMassagesToMassagesDTOs(List<Massage> massages){
        if(massages == null)
            return null;
        List<RequestMassageDTO> massageDTOS = new ArrayList<>();
        massages.forEach(massage -> {
            RequestMassageDTO massageDTO = RequestMassageDTO.builder()
                    .id(massage.getId())
                    .name(massage.getName())
                    .price(massage.getPrice())
                    .duration(massage.getDuration())
                    .mastersIDs(massage.getMasters().stream().map(User::getId).toList())
                    .build();

           massageDTOS.add(massageDTO);
        });
        return massageDTOS;
    }


    protected List<Massage> mapMassagesDTOsToMassages(List<RequestMassageDTO> massagesDTOs){
        if(massagesDTOs == null)
            return null;

        List<Massage> massages = new ArrayList<>();
        massagesDTOs.forEach(massageDTO -> {
            assert massageDTO.getMastersIDs() != null;
            Massage massage = Massage.builder()
                    .id(massageDTO.getId())
                    .name(massageDTO.getName())
                    .price(massageDTO.getPrice())
                    .duration(massageDTO.getDuration())
                    .masters(massageDTO.getMastersIDs().stream()
                            .map(masterId -> masterRepository.findById(masterId).orElse(null))
                            .toList()
                    )
                    .build();
            massages.add(massage);
        });

        return massages;
    }

    protected List<Massage> mapMassagesNamesToMassages(List<String> names){
        if(names == null)
            return null;
        return names.stream()
                .map(name -> massageRepository.findByName(name))
                .toList();
    }

    protected List<String> mapMassagesToMassagesNames(List<Massage> massages){
        if(massages == null)
            return null;
        return massages.stream()
                .map(Massage::getName)
                .toList();
    }

    protected List<Long> mapMassagesToMassagesIDs(List<Massage> massages){
        if(massages == null)
            return null;
        return massages.stream()
                .map(Massage::getId)
                .toList();
    }

    protected List<Massage> mapMassagesIDsToMassages(List<Long> massagesIDs){
        if(massagesIDs == null)
            return null;

        return massagesIDs.stream()
                .map(massageID -> massageRepository.findById(massageID).orElse(null))
                .toList();
    }

    protected List<Long> salonsToSalonsIDs(List<Salon> salons){
        if(salons == null)
            return null;

        return salons.stream()
                .map(Salon::getId)
                .toList();
    }

    protected List<String> salonsToSalonsNames(List<Salon> salons){
        if(salons == null)
            return null;

        return salons.stream()
                .map(salon -> salon.getName().concat(" , ").concat(salon.getAddress().toString()))
                .toList();
    }

    protected List<Long> mapAppointmentsToAppointmentsIDs(List<Appointment> appointments){
        if(appointments == null)
            return null;

        return appointments.stream()
                .map(Appointment::getId)
                .toList();
    }

    protected List<Appointment> mapAppointmentsIDsToAppointments(List<Long> appointmentsIDs){
        if(appointmentsIDs == null)
            return null;
        return appointmentsIDs.stream()
                .map(appointmentsID -> appointmentRepository.findById(appointmentsID).orElse(null))
                .toList();
    }
}
