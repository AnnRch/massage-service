package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.model.*;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.repo.CabinetRepository;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.LongAccumulator;

@Mapper(componentModel = "spring")
public abstract class SalonMapper {

    @Autowired
    private MasterRepository masterRepository;

    @Autowired
    private CabinetRepository cabinetRepository;


    @Autowired
    private AppointmentRepository appointmentRepository;

    @Mapping(source = "number", target = "address.number")
    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "street", target = "address.street")
    @Mapping(source = "openTimeDTO", target = "openTime", qualifiedByName = {"openTimeDTOToOpenTime"})
    @Mapping(source = "closedTimeDTO", target = "closedTime", qualifiedByName = {"closedTimeDTOToClosedTime"})
    public abstract Salon creationRequestSalonDTOToSalon(CreationSalonDTO salonDTO);

    @Mapping(source="address.city", target = "city")
    @Mapping(source = "address.street", target = "street")
    @Mapping(source = "address.number", target = "number")
    @Mapping(source = "openTime", target = "openTimeDTO", qualifiedByName = {"openTimeToOpenTimeDTO"})
    @Mapping(source = "closedTime", target = "closedTimeDTO", qualifiedByName = {"closedTimeToClosedTimeDTO"})
    public abstract CreationSalonDTO salonToCreationRequestSalonDTO(Salon salon);
//
    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "number", target = "address.number")
    @Mapping(source = "street", target = "address.street")
    @Mapping(source = "cabinetsIDs", target = "cabinets")
    @Mapping(source = "mastersIDs", target = "masters")
    @Mapping(source = "appointmentsIDs", target = "appointments")
    @Mapping(source = "openTimeDTO", target = "openTime", qualifiedByName = {"openTimeDTOToOpenTime"})
    @Mapping(source = "closedTimeDTO", target = "closedTime", qualifiedByName = {"closedTimeDTOToClosedTime"})
    public abstract Salon requestSalonDTOToSalon(RequestSalonDTO salonDTO);

    @Mapping(source="address.city", target = "city")
    @Mapping(source = "address.street", target = "street")
    @Mapping(source = "address.number", target = "number")
    @Mapping(source = "cabinets", target = "cabinetsIDs")
    @Mapping(source = "masters", target = "mastersIDs")
    @Mapping(source = "appointments", target = "appointmentsIDs")
    @Mapping(source = "openTime", target = "openTimeDTO", qualifiedByName = {"openTimeToOpenTimeDTO"})
    @Mapping(source = "closedTime", target = "closedTimeDTO", qualifiedByName = {"closedTimeToClosedTimeDTO"})
    public abstract RequestSalonDTO salonToRequestSalonDTO(Salon salon);

    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "number", target = "address.number")
    @Mapping(source = "street", target = "address.street")
    @Mapping(source = "cabinetsIDs", target = "cabinets")
    @Mapping(source = "mastersNames", target = "masters")
    @Mapping(source = "appointmentsIDs", target = "appointments")
    @Mapping(source = "openTimeDTO", target = "openTime", qualifiedByName = {"openTimeDTOToOpenTime"})
    @Mapping(source = "closedTimeDTO", target = "closedTime", qualifiedByName = {"closedTimeDTOToClosedTime"})
    public abstract Salon responseSalonDTOToSalon(ResponseSalonDTO salonDTO);

    @Mapping(source="address.city", target = "city")
    @Mapping(source = "address.street", target = "street")
    @Mapping(source = "address.number", target = "number")
    @Mapping(source = "cabinets", target = "cabinetsIDs")
    @Mapping(source = "masters", target = "mastersNames")
    @Mapping(source = "appointments", target = "appointmentsIDs")
    @Mapping(source = "openTime", target = "openTimeDTO", qualifiedByName = {"openTimeToOpenTimeDTO"})
    @Mapping(source = "closedTime", target = "closedTimeDTO", qualifiedByName = {"closedTimeToClosedTimeDTO"})
    public abstract ResponseSalonDTO salonToResponseSalonDTO(Salon salon);


    protected List<Master> mapMastersNamesToMasters(List<String> mastersNames){
        if(mastersNames == null)
            return null;

        return mastersNames.stream()
                .map(masterName -> masterName.substring(masterName.indexOf(',') + 1))
                .map(masterName -> masterRepository.findByEmail(masterName))
                .toList();
    }

    protected String mapAddressToSalonAddress(Address address){
        if(address == null)
            return null;
        return address.getCity() + " , "
                + address.getStreet() + " , "
                + address.getNumber();
    }

    protected List<Long> mapCabinetsToCabinetsIDs(List<Cabinet> cabinets){
        if(cabinets == null)
            return null;

        return cabinets.stream()
                .map(Cabinet::getId)
                .toList();
    }

    protected List<String> mapMastersToMastersNames(List<Master> masters){
        if(masters == null)
            return null;
        return masters.stream()
                .map(master -> master.getName()
                        .concat(" , " + master.getEmail()))
                .toList();
    }

    protected List<Long> mapMastersToMastersIDs(List<Master> masters){
        if(masters == null)
            return null;
        return masters.stream()
                .map(User::getId)
                .toList();
    }

    protected List<Master> mapMastersIDsToMasters(List<Long> mastersIDs){
        if(mastersIDs == null)
            return null;

        return mastersIDs.stream()
                .map(masterID -> masterRepository.findById(masterID).orElse(null))
                .toList();
    }

    protected List<Cabinet> mapCabinetsIDsToCabinets(List<Long> cabinetsIDs){
        if(cabinetsIDs == null)
            return null;
        return cabinetsIDs.stream()
                .map(cabinetID -> cabinetRepository.findById(cabinetID).orElse(null))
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

    @Named("openTimeToOpenTimeDTO")
    protected String mapOpenTimeToOpenTimeDTO(LocalTime openTime){
        return openTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Named("closedTimeToClosedTimeDTO")
    protected String mapClosedTimeToClosedTimeDTO(LocalTime closedTime){
        return closedTime.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Named("openTimeDTOToOpenTime")
    protected LocalTime mapOpenTimeDTOToOpenTime(String openTimeDTO){
        return LocalTime.parse(openTimeDTO, DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Named("closedTimeDTOToClosedTime")
    protected LocalTime mapClosedTimeDTOToClosedTime(String closedTime){
        return LocalTime.parse(closedTime, DateTimeFormatter.ofPattern("HH:mm"));
    }
}
