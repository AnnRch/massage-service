package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationRequestAppointmentDTO;
import com.example.massage.service.responseDTO.ResponseAppointmentDTO;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.updaterequestDTO.RequestAppointmentDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

public interface AppointmentService {
    List<ResponseAppointmentDTO> getAll();
    Page<ResponseAppointmentDTO> getAll(int page, int size, String sortBy, String direction);
    ResponseAppointmentDTO getAppointmentById(Long id);

    List<ResponseAppointmentDTO> getAllBySalonId(Long id);
    List<ResponseAppointmentDTO> getAllBySalonAndMaster(Long id, String email);
    Page<ResponseAppointmentDTO> getAllByDate(String date,int page, int size, String sortBy, String direction);
    List<ResponseAppointmentDTO> getAllBySalonIdAndDate(Long id, String date);
    List<ResponseAppointmentDTO> getAllBySalonAndMasterAndDate(Long id, String email, String date);

    List<ResponseCabinetDTO> getCabinetsBySalonAndDateAndTime(Long salonId, String date, String time);
    List<ResponseMasterDTO> getAllMastersBySalonAndDateAndMassageAndTime( Long salonId, String date, Long massageId, String time);
    ResponseMasterDTO getSuitableMasterForClientRequest(Long salonId, LocalDate date, Long massageId, LocalTime time);


    List<ResponseMasterDTO> getAllMastersByAppointmentDate(String date);
//    Map<LocalTime, LocalTime> getAppointmentsTimesForMasterAndDate(String date, String masterEmail);
    List<LocalTime> getFreeTimesForMasterAndDate(Long salonId, String date, String masterEmail);


    List<ResponseAppointmentDTO> getAppointmentsByDateAndSalon(LocalDate date, RequestSalonDTO salonDTO);
    List<ResponseAppointmentDTO> getAppointmentsByDateAndMasterEmail(LocalDate date, String masterEmail);
    List<ResponseAppointmentDTO> getAllFreeAppointmentsForDate(LocalDate date);

    ResponseAppointmentDTO createAppointment(CreationRequestAppointmentDTO appointmentDTO);

    ResponseAppointmentDTO updateAppointmentById(Long id, RequestAppointmentDTO appointmentDTO);
    ResponseAppointmentDTO updateTotalAmountByAppointmentId(Long id, Integer amount);
    ResponseAppointmentDTO cancelAppointmentByDateTimeAndClient(LocalDateTime dateTime, String clientPhone);

    void deleteAppointmentByDateTimeAndMaster(LocalDateTime dateTime, String masterPhone);
    void deleteAllAppointmentsByDateAndMaster(LocalDate date, String masterPhone);

    void deleteAppointmentById(Long id);
    void deleteAppointmentsByMasterAndDateAndSalon(String masterEmail, String date, Long salonId);
}
