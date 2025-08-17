package com.example.massage.service.service;

import com.example.massage.service.mappers.SalonMapper;
import com.example.massage.service.model.*;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.impl.SalonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class SalonServiceTest {

    @Mock
    private SalonRepository salonRepository;

    @Mock
    private MasterRepository masterRepository;

    @Mock
    private SalonMapper salonMapper;

    @InjectMocks
    private SalonServiceImpl salonService;


    private Master master, masterEleonora, masterTanya;
    private ResponseMasterDTO masterDTO, masterEleonoraDTO, masterTanyaDTO;
    private Salon salon;
    private ResponseSalonDTO salonDTO;

    @BeforeEach
    void setUpSalon(){
        salon = Salon.builder()
                .id(10L)
                .address(new Address("Batumi", "Oberlianin", 2))
                .openTime(LocalTime.parse("10:00", DateTimeFormatter.ofPattern("HH:mm")))
                .closedTime(LocalTime.parse("22:00", DateTimeFormatter.ofPattern("HH:mm")))
                .name("Touch of magic")
                .masters(List.of())
                .cabinets(List.of())
                .appointments(List.of())
                .build();

        salonDTO = ResponseSalonDTO.builder()
                .appointmentsIDs(salon.getAppointments().stream().
                        map(Appointment::getId)
                        .toList())
                .cabinetsIDs(salon.getCabinets().stream()
                        .map(Cabinet::getId)
                        .toList())
                .city(salon.getAddress().getCity())
                .street(salon.getAddress().getStreet())
                .number(String.valueOf(salon.getAddress().getNumber()))
                .closedTimeDTO(salon.getClosedTime().toString())
                .openTimeDTO(salon.getOpenTime().toString())
                .name(salon.getName())
                .mastersNames(salon.getMasters().stream()
                        .map(master -> master.getName().concat(",").concat(master.getEmail()))
                        .toList())
                .build();
    }

    @BeforeEach
    void setUpMasters(){
        master = Master.builder()
                .id(1L)
                .gender('F')
                .phone("345-09")
                .name("Lilia Krasula")
                .role(Role.USER)
                .email("lilia@gmail.com")
                .password("pass1")
                .appointments(List.of())
                .massages(List.of())
                .salons(List.of())
                .build();

        masterEleonora = Master.builder()
                .id(2L)
                .gender('F')
                .phone("389-09")
                .name("Eleonora Belan")
                .role(Role.USER)
                .email("elya@gmail.com")
                .password("pass2")
                .appointments(List.of())
                .massages(List.of())
                .salons(List.of())
                .build();

        masterTanya = Master.builder()
                .id(3L)
                .gender('F')
                .phone("899-09")
                .name("Tanya Vakulenko")
                .role(Role.USER)
                .email("tanya@gmail.com")
                .password("pass3")
                .appointments(List.of())
                .massages(List.of())
                .salons(List.of())
                .build();

        masterDTO = ResponseMasterDTO.builder()
                .phone(master.getPhone())
                .email(master.getEmail())
                .role(master.getRole().toString())
                .massagesNames(master.getMassages().stream().map(Massage::getName).toList())
                .name(master.getName())
                .gender(master.getGender())
                .id(master.getId())
                .appointmentsIDs(master.getAppointments().stream().map(Appointment::getId).toList())
                .massagesNames(master.getMassages().stream().map(Massage::getName).toList())
                .build();

        masterEleonoraDTO = ResponseMasterDTO.builder()
                .phone(masterEleonora.getPhone())
                .email(masterEleonora.getEmail())
                .role(masterEleonora.getRole().toString())
                .massagesNames(masterEleonora.getMassages().stream().map(Massage::getName).toList())
                .name(masterEleonora.getName())
                .gender(masterEleonora.getGender())
                .id(masterEleonora.getId())
                .appointmentsIDs(masterEleonora.getAppointments().stream().map(Appointment::getId).toList())
                .massagesNames(masterEleonora.getMassages().stream().map(Massage::getName).toList())
                .build();


        masterTanyaDTO = ResponseMasterDTO.builder()
                .phone(masterTanya.getPhone())
                .email(masterTanya.getEmail())
                .role(masterTanya.getRole().toString())
                .massagesNames(masterTanya.getMassages().stream().map(Massage::getName).toList())
                .name(masterTanya.getName())
                .gender(masterTanya.getGender())
                .id(masterTanya.getId())
                .appointmentsIDs(masterTanya.getAppointments().stream().map(Appointment::getId).toList())
                .massagesNames(masterTanya.getMassages().stream().map(Massage::getName).toList())
                .build();
    }

    @Test
    void addMasterToSalon(){

    }

    @Test
    void addCabinetToSalon(){

    }

    @Test
    void deleteMasterFromSalon(){

    }

    @Test
    void deleteCabinetFromSalon(){

    }
}
