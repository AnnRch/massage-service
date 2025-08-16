package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.creationrequestDTO.CreationRequestCabinetDTO;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.model.Cabinet;
import com.example.massage.service.model.Salon;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class CabinetMapper {

    @Autowired
    private SalonRepository salonRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Mapping(source = "salonID", target = "salon")
    public abstract Cabinet creationRequestCabinetDTOToCabinet(CreationRequestCabinetDTO cabinetDTO);

    @Mapping(source = "salon", target = "salonID")
    public  abstract CreationRequestCabinetDTO cabinetToCreationRequestCabinetDTO(Cabinet cabinet);
//
    @Mapping(source = "salonID", target = "salon")
    @Mapping(source = "appointmentsIDs", target = "appointments")
    public abstract Cabinet requestCabinetDTOToCabinet(RequestCabinetDTO cabinetDTO);

    @Mapping(source = "salon", target = "salonID")
    @Mapping(source = "appointments", target = "appointmentsIDs")
     public  abstract RequestCabinetDTO cabinetToRequestCabinetDTO(Cabinet cabinet);
//
    @Mapping(source = "salonID", target = "salon")
    @Mapping(source = "appointmentsIDs", target = "appointments")
    public  abstract Cabinet reponseCabinetDTOToCabinet(ResponseCabinetDTO cabinetDTO);

   @Mapping(source = "salon", target = "salonID")
   @Mapping(source = "appointments", target = "appointmentsIDs")
   public abstract ResponseCabinetDTO cabinetToResponseCabinetDTO(Cabinet cabinet);

   protected Long mapSalonToSalonID(Salon salon){
       return salon == null ? null : salon.getId();
   }

   protected Salon mapSalonIdToSalon(Long id){
       return id == null ? null : salonRepository.findById(id).orElse(null);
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
