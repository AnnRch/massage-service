package com.example.massage.service.service;

import com.example.massage.service.responseDTO.ResponsePaymentDTO;
import com.example.massage.service.updaterequestDTO.RequestAppointmentDTO;
import com.example.massage.service.updaterequestDTO.RequestPaymentDTO;

import java.time.LocalDate;
import java.util.List;

public interface PaymentService {
    List<ResponsePaymentDTO> getAllPaymentsByAppointment(RequestAppointmentDTO appointmentDTO);
    List<ResponsePaymentDTO> getAllPaymentsByDateAndClient(LocalDate date, String clientPhone);
    List<ResponsePaymentDTO> getAllPaymentsByDateAndMassage(LocalDate date, String massageName);
    ResponsePaymentDTO addPayment(RequestPaymentDTO paymentDTO);
    ResponsePaymentDTO updatePayment(RequestPaymentDTO paymentDTO);
    void deletePaymentByAppointment(RequestAppointmentDTO appointmentDTO);
}
