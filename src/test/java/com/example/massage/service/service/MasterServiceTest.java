package com.example.massage.service.service;

import com.example.massage.service.mappers.MassageMapper;
import com.example.massage.service.mappers.MasterMapper;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.model.Massage;
import com.example.massage.service.model.Master;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.MassageRepository;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.service.impl.MasterServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MasterServiceTest {

    @Mock
    private MasterRepository masterRepository;

    @Mock
    private MasterMapper masterMapper;

    @Mock
    private MassageRepository massageRepository;

    @Mock
    private MassageMapper massageMapper;

    @InjectMocks
    private MasterServiceImpl masterService;

    private Master master, masterEleonora, masterTanya;
    private ResponseMasterDTO masterDTO, masterEleonoraDTO, masterTanyaDTO;
    private Massage faceClassic, fullBody, relax, sports, feet;

    @BeforeEach
    void setUpMaster(){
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

    @BeforeEach
    void setUpMassages(){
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

    @Test
    void addMassageToMasterTest(){
        String email = master.getEmail();
        Long id = faceClassic.getId();
        Master savedMaster = master;
        savedMaster.setMassages(List.of(faceClassic));

        ResponseMasterDTO expectedDTO = ResponseMasterDTO.builder()
                .massagesNames(List.of(faceClassic.getName()))
                .phone(master.getPhone())
                .email(master.getEmail())
                .role(master.getRole().toString())
                .appointmentsIDs(masterDTO.getAppointmentsIDs())
                .id(master.getId())
                .gender(master.getGender())
                .salonsNames(masterDTO.getSalonsNames())
                .build();

        when(masterRepository.findByEmail(email)).thenReturn(master);
        when(massageRepository.findById(id)).thenReturn(Optional.ofNullable(faceClassic));

        when(masterMapper.masterToResponseMasterDTO(master)).thenReturn(masterDTO);
        when(masterRepository.save(master)).thenReturn(savedMaster);
        when(masterMapper.masterToResponseMasterDTO(savedMaster)).thenReturn(expectedDTO);

        ResponseMasterDTO actualDTO = masterService.addMassageToMaster(email, id);
        Assertions.assertNotNull(actualDTO);
        Assertions.assertEquals(expectedDTO.getName(), actualDTO.getName());
        Assertions.assertEquals(1, actualDTO.getMassagesNames().size());

        verify(massageRepository).findById(id);
        verify(masterRepository).findByEmail(email);
        verify(masterMapper).masterToResponseMasterDTO(master);
        verify(masterMapper).masterToResponseMasterDTO(savedMaster);
    }

    @Test
    void deleteMassageFromMasterTest(){
        Long massageId = faceClassic.getId();
        String email = master.getEmail();
        Master updatedMaster = master;
        updatedMaster.deleteMassage(faceClassic);

        ResponseMasterDTO expectedDTO = ResponseMasterDTO.builder()
                .massagesNames(List.of())
                .phone(master.getPhone())
                .email(master.getEmail())
                .role(master.getRole().toString())
                .appointmentsIDs(masterDTO.getAppointmentsIDs())
                .id(master.getId())
                .gender(master.getGender())
                .salonsNames(masterDTO.getSalonsNames())
                .build();


        when(masterRepository.findByEmail(email)).thenReturn(master);
        when(massageRepository.findById(massageId)).thenReturn(Optional.ofNullable(faceClassic));
        when(masterMapper.masterToResponseMasterDTO(master)).thenReturn(masterDTO);

        when(masterRepository.save(master)).thenReturn(updatedMaster);
        when(masterMapper.masterToResponseMasterDTO(updatedMaster)).thenReturn(expectedDTO);


        ResponseMasterDTO actualDTO = masterService.deleteMassageFromMaster(email, massageId);

        Assertions.assertEquals(0, actualDTO.getMassagesNames().size());


        verify(masterRepository).findByEmail(email);
        verify(massageRepository).findById(massageId);
        verify(masterMapper).masterToResponseMasterDTO(master);
        verify(masterMapper).masterToResponseMasterDTO(updatedMaster);

    }

    @Test
    void getMastersByMassageTest(){

        String massageName = feet.getName();

        masterTanya.addMassage(feet);
        master.addMassage(faceClassic);
        master.addMassage(fullBody);
        masterEleonora.addMassage(fullBody);
        masterEleonora.addMassage(feet);

        List<Master> masters = List.of(master, masterEleonora, masterTanya);
        List<ResponseMasterDTO> expectedList = List.of(masterEleonoraDTO, masterTanyaDTO);

        when(masterRepository.findAll()).thenReturn(masters);
        when(masterMapper.masterToResponseMasterDTO(masterEleonora)).thenReturn(masterEleonoraDTO);
        when(masterMapper.masterToResponseMasterDTO(masterTanya)).thenReturn(masterTanyaDTO);

        List<ResponseMasterDTO> actualList = masterService.getMastersByMassage(massageName);

        Assertions.assertEquals(expectedList.size(), actualList.size());

        verify(masterRepository).findAll();
        verify(masterMapper).masterToResponseMasterDTO(masterEleonora);
        verify(masterMapper).masterToResponseMasterDTO(masterTanya);

    }
}
