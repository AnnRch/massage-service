package com.example.massage.service.service;

import com.example.massage.service.mappers.AppointmentMapper;
import com.example.massage.service.mappers.CabinetMapper;
import com.example.massage.service.mappers.MasterMapper;
import com.example.massage.service.model.*;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.*;
import com.example.massage.service.responseDTO.ResponseAppointmentDTO;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.service.impl.AppointmentServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private AppointmentMapper appointmentMapper;

    @Mock
    private SalonRepository salonRepository;

    @Mock
    private MassageRepository massageRepository;

    @Mock
    private MasterRepository masterRepository;

    @Mock
    private MasterMapper masterMapper;

    @InjectMocks
    private AppointmentServiceImpl appointmentService;


    private List<Appointment> mockList;
    private Appointment appointment1, appointment2, appointment3;
    private ResponseAppointmentDTO dto1, dto2, dto3;
    private Salon salon;
    private Master master;
    private Master masterLilia, masterEleonora, masterLuba;
    private ResponseMasterDTO masterDTO1, masterDTO2, masterDTO3;
    private Massage faceClassic, fullBody, sports, relax, feet;
    private CabinetRepository cabinetRepository;
    private CabinetMapper cabinetMapper;
    private Cabinet cabinet1, cabinet2, cabinet3;
    private ResponseCabinetDTO cabinetDTO1, cabinetDTO2, cabinetDTO3;


    @BeforeEach
    void setCabinets(){
        cabinet1 = new Cabinet(1L,110,"lower",salon,List.of());

        cabinet2 = Cabinet.builder()
                .id(2L)
                .number(120)
                .bedSize("lower")
                .salon(salon)
                .appointments(List.of())
                .build();

        cabinet3 = Cabinet.builder()
                .id(3L)
                .number(130)
                .bedSize("higher")
                .salon(salon)
                .appointments(List.of())
                .build();

        cabinetDTO1 = ResponseCabinetDTO.builder()
                .id(cabinet1.getId())
                .appointmentsIDs(cabinet1.getAppointments().stream()
                        .map(Appointment::getId).toList())
                .bedSize(cabinet1.getBedSize())
                .number(cabinet1.getNumber())
                .build();

        cabinetDTO2 = ResponseCabinetDTO.builder()
                .id(cabinet2.getId())
                .appointmentsIDs(cabinet2.getAppointments().stream()
                        .map(Appointment::getId).toList())
                .bedSize(cabinet2.getBedSize())
                .number(cabinet2.getNumber())
                .build();


        cabinetDTO3 = ResponseCabinetDTO.builder()
                .id(cabinet3.getId())
                .appointmentsIDs(cabinet3.getAppointments().stream()
                        .map(Appointment::getId).toList())
                .bedSize(cabinet3.getBedSize())
                .number(cabinet3.getNumber())
                .build();
    }

    @BeforeEach
    void setMassages(){
        faceClassic = Massage.builder()
                .id(90L)
                .name("Face classic")
                .duration(40L)
                .price(75)
                .build();

        fullBody = Massage.builder()
                .id(100L)
                .name("Full body classic")
                .duration(60L)
                .price(110)
                .build();

        sports = Massage.builder()
                .id(190L)
                .name("Full body sports")
                .duration(60L)
                .price(120)
                .build();

        relax = Massage.builder()
                .id(290L)
                .name("Full body relax")
                .duration(60L)
                .price(110)
                .build();

        feet = Massage.builder()
                .name("feet classic")
                .duration(20L)
                .price(70)
                .build();
    }


    @BeforeEach
    void setUp(){

        salon = new Salon(
                1L,
                "Touch of",
                new Address("batumi","Oberliani",2),
                LocalTime.parse("10:00", DateTimeFormatter.ofPattern("HH:mm")),
                LocalTime.parse("22:00", DateTimeFormatter.ofPattern("HH:mm")),
                List.of(),
                List.of(),
                List.of());

        master = Master.builder()
                .id(10L)
                .role(Role.USER)
                .name("Inna Chernaya")
                .email("inna@gmail.com")
                .gender('F')
                .phone("789-09")
                .password("pass")
                .appointments(List.of())
                .massages(List.of())
                .build();


        appointment1 = new Appointment(
                3L,
                LocalDate.parse("2025-08-16",DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                LocalTime.parse("13:00",DateTimeFormatter.ofPattern("HH:mm")),
                masterLuba,
                salon,
                new Massage(1L,"Neck shoulders",Long.valueOf(20),50, List.of()),
                new Cabinet(1L, 110, "higher", salon, List.of()),
                new Client(2L,"Nastya","nastya@gmail.com","pass_nastya","789-09",'F',"notes", Role.USER,List.of()),
                new Admin(3L,"Marina","marina@gmail.com","pass_marina","456-09",'F',"456-098",Role.ADMIN, List.of()),
                List.of());


        appointment2 =  new Appointment(
                2L,
                LocalDate.parse("2025-08-16",DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                LocalTime.parse("17:00",DateTimeFormatter.ofPattern("HH:mm")),
                masterLuba,
                salon,
                new Massage(11L,"Face classic",Long.valueOf(40),75, List.of()),
                new Cabinet(2L, 120, "lower",salon, List.of()),
                new Client(2L,"Alya","alya@gmail.com","pass_alya","789-67-09",'F',"notes", Role.USER,List.of()),
                new Admin(3L,"Marina","marina@gmail.com","pass_marina","456-09",'F',"456-098",Role.ADMIN, List.of()),
                List.of());


        appointment3 = new Appointment(
                1L,
                LocalDate.parse("2025-08-16",DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                LocalTime.parse("11:00",DateTimeFormatter.ofPattern("HH:mm")),
                masterLuba,
                salon,
                new Massage(1L,"Neck shoulders",Long.valueOf(20),50, List.of()),
                new Cabinet(3L,130,"lower",salon,List.of()),
                new Client(2L,"Nika","nika@gmail.com","pass_nika","789-456-09",'F',"notes", Role.USER,List.of()),
                new Admin(3L,"Marina","marina@gmail.com","pass_marina","456-09",'F',"456-098",Role.ADMIN, List.of()),
                List.of());


        dto1 = ResponseAppointmentDTO.builder()
                .masterEmail(masterLuba.getEmail())
                .salonID(salon.getId())
                .adminEmail(appointment1.getAdmin().getEmail())
                .cabinetID(Math.toIntExact(appointment1.getCabinet().getId()))
                .clientEmail(String.valueOf(appointment1.getCabinet().getId()))
                .dateDTO(appointment1.getDate().toString())
                .massageName(appointment1.getMassage().getName())
                .totalAmount(appointment1.getTotalAmount())
                .timeDTO(appointment1.getTime().toString())
                .build();

        dto2 = ResponseAppointmentDTO.builder()
                .masterEmail(masterLuba.getEmail())
                .salonID(salon.getId())
                .adminEmail(appointment2.getAdmin().getEmail())
                .cabinetID(Math.toIntExact(appointment2.getCabinet().getId()))
                .clientEmail(String.valueOf(appointment1.getCabinet().getId()))
                .dateDTO(appointment2.getDate().toString())
                .massageName(appointment2.getMassage().getName())
                .totalAmount(appointment2.getTotalAmount())
                .timeDTO(appointment2.getTime().toString())
                .build();


        dto3 = ResponseAppointmentDTO.builder()
                .masterEmail(masterLuba.getEmail())
                .salonID(salon.getId())
                .adminEmail(appointment3.getAdmin().getEmail())
                .cabinetID(Math.toIntExact(appointment3.getCabinet().getId()))
                .clientEmail(String.valueOf(appointment1.getCabinet().getId()))
                .dateDTO(appointment3.getDate().toString())
                .massageName(appointment3.getMassage().getName())
                .totalAmount(appointment3.getTotalAmount())
                .timeDTO(appointment3.getTime().toString())
                .build();


    }

    @BeforeEach
    void setMastersDTOs(){

        masterLilia = Master.builder()
                .id(12L)
                .massages(List.of(faceClassic,fullBody,relax))
                .appointments(List.of())
                .name("Lilia Krasula")
                .role(Role.USER)
                .email("lilly@gmail.com")
                .phone("32647-09")
                .password("passL")
                .gender('F')
                .build();

        masterEleonora = Master.builder()
                .id(13L)
                .massages(List.of(relax, fullBody, faceClassic, feet))
                .appointments(List.of())
                .phone("76-09")
                .gender('F')
                .password("passs")
                .role(Role.USER)
                .email("elya@gmail.com")
                .build();

        masterLuba = Master.builder()
                .id(56L)
                .massages(List.of(sports, fullBody, feet))
                .appointments(List.of())
                .phone("789-09")
                .gender('F')
                .email("luba@gmail.com")
                .role(Role.USER)
                .build();


        masterDTO1 = ResponseMasterDTO.builder()
                .id(masterEleonora.getId())
                .name(masterEleonora.getName())
                .role(masterEleonora.getRole().toString())
                .email(masterEleonora.getEmail())
                .massagesNames(masterEleonora.getMassages().stream().map(Massage::getName).toList())
                .phone(masterEleonora.getPhone())
                .build();

        masterDTO2 = ResponseMasterDTO.builder()
                .id(masterLuba.getId())
                .name(masterLuba.getName())
                .role(masterLuba.getRole().toString())
                .email(masterLuba.getEmail())
                .massagesNames(masterLuba.getMassages().stream().map(Massage::getName).toList())
                .phone(masterLuba.getPhone())
                .build();

        masterDTO3 = ResponseMasterDTO.builder()
                .id(masterLilia.getId())
                .name(masterLilia.getName())
                .role(masterLilia.getRole().toString())
                .email(masterLilia.getEmail())
                .massagesNames(masterLilia.getMassages().stream().map(Massage::getName).toList())
                .phone(masterLilia.getPhone())
                .build();
    }



    @Test
    void testGetAllBySalonAndMasterAndDatePositive(){
        Long salonId = 1L;
        String masterEmail = "inna@gmail.com";
        String date = "2025-08-16";

        when(salonRepository.findById(salonId)).thenReturn(Optional.of(salon));
        when(masterRepository.findByEmail(master.getEmail())).thenReturn(master);

        List<Appointment> mockList = List.of(appointment1, appointment2, appointment3);

        when(appointmentRepository
                .findAllBySalonIdAndMasterEmailAndDate(salonId, master.getEmail(), LocalDate.parse(date,DateTimeFormatter.ofPattern("yyyy-MM-dd"))))
                .thenReturn(mockList);

        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment1)).thenReturn(dto1);
        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment2)).thenReturn(dto2);
        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment3)).thenReturn(dto3);

        List<ResponseAppointmentDTO> results = appointmentService.getAllBySalonAndMasterAndDate(salonId, masterEmail, date);

        Assertions.assertEquals(3, results.size());
        verify(appointmentRepository,times(1))
                .findAllBySalonIdAndMasterEmailAndDate(
                        salonId,
                        master.getEmail(),
                        LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                );


    }


    @Test
    void getAllTestPositive(){

        List<Appointment> mockList = List.of(appointment1, appointment2, appointment3);

        when(appointmentRepository.findAll()).thenReturn(mockList);

        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment1)).thenReturn(dto1);
        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment2)).thenReturn(dto2);
        when(appointmentMapper.appointmentToResponseAppointmentDTO(appointment3)).thenReturn(dto3);

        List<ResponseAppointmentDTO> results = appointmentService.getAll();

        Assertions.assertEquals(3,results.size());
        verify(appointmentRepository,times(1)).findAll();
    }

}

