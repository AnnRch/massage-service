package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestAppointmentDTO;
import com.example.massage.service.model.*;
import com.example.massage.service.model.enums.Status;
import com.example.massage.service.repo.*;
import com.example.massage.service.responseDTO.ResponseAppointmentDTO;
import com.example.massage.service.updaterequestDTO.RequestAppointmentDTO;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.annotation.ManagedNotification;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class AppointmentMapper {

    @Autowired
    private SalonRepository salonRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private MassageRepository massageRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CabinetRepository cabinetRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private MasterRepository masterRepository;

    @Mapping(source = "massageID", target = "massage")
    @Mapping(source = "clientEmail", target = "client")
    @Mapping(source = "adminEmail", target = "admin")
    @Mapping(source = "cabinetID", target = "cabinet")
    @Mapping(source = "masterEmail", target = "master")
    @Mapping(source = "salonID", target = "salon")
    @Mapping(source = "dateDTO", target = "date", qualifiedByName = {"dateDTOToDate"})
    @Mapping(source = "timeDTO", target = "time", qualifiedByName = {"timeDTOToTime"})
    public abstract Appointment creationRequestAppointmentDTOToAppointment(CreationRequestAppointmentDTO appointmentDTO);


    @Mapping(source = "massage", target = "massageID")
    @Mapping(source = "cabinet", target = "cabinetID")
    @Mapping(source = "client", target = "clientEmail")
    @Mapping(source = "admin", target = "adminEmail")
    @Mapping(source="master", target = "masterEmail")
    @Mapping(source = "salon", target = "salonID")
    @Mapping(source = "date", target = "dateDTO", qualifiedByName = {"dateToDateDTO"})
    @Mapping(source = "time", target = "timeDTO", qualifiedByName = {"timeToTimeDTO"})
    public abstract CreationRequestAppointmentDTO appointmentToCreationRequestAppointmentDTO(Appointment appointment);
//
    @Mapping(source = "paymentsIDs", target = "payments")
    @Mapping(source = "massageID", target = "massage")
    @Mapping(source = "clientEmail", target = "client")
    @Mapping(source = "adminEmail", target = "admin")
    @Mapping(source = "cabinetID", target = "cabinet")
    @Mapping(source = "masterEmail", target = "master")
    @Mapping(source = "salonID", target = "salon")
    @Mapping(source = "dateDTO", target = "date", qualifiedByName = {"dateDTOToDate"})
    @Mapping(source = "timeDTO", target = "time", qualifiedByName = {"timeDTOToTime"})
    public abstract Appointment requestAppointmentDTOToAppointment(RequestAppointmentDTO appointmentDTO);

    @Mapping(source = "payments", target = "paymentsIDs")
    @Mapping(source = "massage", target = "massageID")
    @Mapping(source = "cabinet", target = "cabinetID")
    @Mapping(source = "client", target = "clientEmail")
    @Mapping(source = "admin", target = "adminEmail")
    @Mapping(source = "master", target = "masterEmail")
    @Mapping(source = "salon", target = "salonID")
    @Mapping(source = "date", target = "dateDTO", qualifiedByName = {"dateToDateDTO"})
    @Mapping(source = "time", target = "timeDTO", qualifiedByName = {"timeToTimeDTO"})
    public abstract RequestAppointmentDTO appoinymentToRequestAppointmentDTO(Appointment appointment);
//
    @Mapping(source = "paymentsIDs", target = "payments")
    @Mapping(source = "massageName", target = "massage")
    @Mapping(source = "clientEmail", target = "client")
    @Mapping(source = "adminEmail", target = "admin")
    @Mapping(source = "cabinetID", target = "cabinet")
    @Mapping(source = "masterEmail", target = "master")
    @Mapping(source = "salonID", target = "salon")
    @Mapping(source = "dateDTO", target = "date", qualifiedByName = {"dateDTOToDate"})
    @Mapping(source = "timeDTO", target = "time", qualifiedByName = {"timeDTOToTime"})
    public abstract Appointment responseAppoitnmentDTOToAppointment(ResponseAppointmentDTO appointmentDTO);

    @Mapping(source = "payments", target = "paymentsIDs")
    @Mapping(source = "massage", target = "massageName")
    @Mapping(source = "cabinet", target = "cabinetID")
    @Mapping(source = "client", target = "clientEmail")
    @Mapping(source = "admin", target = "adminEmail")
    @Mapping(source = "master", target = "masterEmail")
    @Mapping(source = "salon", target = "salonID")
    @Mapping(source = "date", target = "dateDTO", qualifiedByName = {"dateToDateDTO"})
    @Mapping(source = "time", target = "timeDTO", qualifiedByName = {"timeToTimeDTO"})
    public abstract ResponseAppointmentDTO appointmentToResponseAppointmentDTO(Appointment appointment);


    protected String mapStatusToString(Status status){
        return status == null ? null : status.toString();
    }

    protected Status mapStringToStatus(String status){
        return  status == null ? null : Status.valueOf(status);
    }

    protected Massage mapMassageNameToMassage(String name){
        return name == null ? null : massageRepository.findByName(name);
    }

    protected String mapMassageToMassageName(Massage massage){

        return massage == null ? null : massage.getName()
                                        .concat("\n")
                                        .concat(String.valueOf(massage.getDuration()))
                                        .concat(" min\n")
                                        .concat(String.valueOf(massage.getPrice()))
                                        .concat(" lar")
                ;
    }

    protected Massage mapMassageIDToMassage(Long id){
        return id == null
                ? null
                : massageRepository.findById(id).orElse(null);
    }

    protected Long mapMassageToMassageID(Massage massage){
        return massage == null ? null : massage.getId();
    }

    protected Long mapCabinetToCabinetID(Cabinet cabinet){
        return cabinet == null ? null : cabinet.getId();
    }

    protected Cabinet mapCabinetIDToCabinet(Long id){
        return id == null
                ? null
                : cabinetRepository.findById(id).orElse(null);
    }

    protected String mapClientToClientEmail(Client client){
        return client == null ? null : client.getName().concat(client.getEmail());
    }

    protected Client mapClientEmailToClient(String email){
        return  email == null
                ? null
                : clientRepository.findByEmail(email);
    }

    protected String mapAdminToAdminEmail(Admin admin){
        return admin == null ? null :  admin.getName().concat(admin.getEmail());
    }

    protected Admin mapAdminEmailToAdmin(String email){
        return email == null ? null
                : adminRepository.findByEmail(email);
    }

    protected List<Long> mapPaymentsToPaymentsIDs(List<Payment> payments){
        if(payments == null)
            return null;
        return payments.stream()
                .map(Payment::getId)
                .toList();
    }


    protected List<Payment> mapPaymentsIDsToPayments(List<Long> paymentIDs){
        if(paymentIDs == null)
            return null;

        return paymentIDs.stream()
                .map(paymentID -> paymentRepository.findById(paymentID).orElse(null))
                .toList();
    }

    protected Long mapSalonToSalonId(Salon salon){
        return salon == null ? null : salon.getId();
    }

    protected Salon mapSalonIdToSalon(Long id){
        return salonRepository.findById(id).orElse(null);
    }

    protected Master mapMasterEmailToMaster(String email){
        return email == null ? null : masterRepository.findByEmail(email);
    }

    protected String mapMasterToMasterEmail(Master master){
        return master == null ? null : master.getName().concat(",").concat(master.getEmail());
    }

    @Named("dateToDateDTO")
    protected String dateToDateDTO(LocalDate date){
        return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    @Named("dateDTOToDate")
    protected LocalDate dateDTOToDate(String dateDTO){
        return LocalDate.parse(dateDTO, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }


    @Named("timeToTimeDTO")
    protected String timeToTimeDTO(LocalTime time){
        return time.format(DateTimeFormatter.ofPattern("HH:mm"));
    }


    @Named("timeDTOToTime")
    protected LocalTime timeDTOToTime(String timeDTO){
        return LocalTime.parse(timeDTO, DateTimeFormatter.ofPattern("HH:mm"));
    }
}
