package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationPaymentDTO;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.model.Payment;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.responseDTO.ResponsePaymentDTO;
import com.example.massage.service.updaterequestDTO.RequestPaymentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PaymentMapper {

    @Autowired
    private  AppointmentRepository appointmentRepository;

    @Mapping(source = "appointmentId", target = "appointment")
    public abstract Payment creationRequestPaymentDTOToPayment(CreationPaymentDTO paymentDTO);

    @Mapping(source = "appointment", target = "appointmentId")
    public  abstract CreationPaymentDTO paymentToCreationRequestPaymentDTO(Payment payment);

    @Mapping(source = "appointmentId", target = "appointment")
    public abstract Payment requestPaymentDTOToPayment(RequestPaymentDTO paymentDTO);

    @Mapping(source = "appointment", target = "appointmentId")
    public abstract  RequestPaymentDTO  paymentToRequestPaymentDTO(Payment payment);

    @Mapping(source = "appointmentId", target = "appointment")
    public  abstract Payment responsePaymentDTOToPayment(ResponsePaymentDTO paymentDTO);

    @Mapping(source = "appointment", target = "appointmentId")
    public  abstract ResponsePaymentDTO paymentToResponsePaymentDTO(Payment payment);

//    default Long map(Appointment appointment){
//        return appointment == null ? null : appointment.getId();
//    }

    protected Long mapAppointmentToAppointmentId(Appointment appointment){
        return appointment == null ? null : appointment.getId();
    }


    protected Appointment mapAppointmentIdToAppointment(Long appointmentId){
        return appointmentId == null
                ? null
                : appointmentRepository.findById(appointmentId).orElse(null);
    }
}
