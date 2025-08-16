package com.example.massage.service.service.impl;

import com.example.massage.service.responseDTO.ResponsePaymentDTO;
import com.example.massage.service.service.PaymentService;
import com.example.massage.service.updaterequestDTO.RequestAppointmentDTO;
import com.example.massage.service.updaterequestDTO.RequestPaymentDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Override
    public List<ResponsePaymentDTO> getAllPaymentsByAppointment(RequestAppointmentDTO appointmentDTO) {
        return List.of();
    }

    @Override
    public List<ResponsePaymentDTO> getAllPaymentsByDateAndClient(LocalDate date, String clientPhone) {
        return List.of();
    }

    @Override
    public List<ResponsePaymentDTO> getAllPaymentsByDateAndMassage(LocalDate date, String massageName) {
        return List.of();
    }

    @Override
    public ResponsePaymentDTO addPayment(RequestPaymentDTO paymentDTO) {
        return null;
    }

    @Override
    public ResponsePaymentDTO updatePayment(RequestPaymentDTO paymentDTO) {
        return null;
    }

    @Override
    public void deletePaymentByAppointment(RequestAppointmentDTO appointmentDTO) {

    }
}
