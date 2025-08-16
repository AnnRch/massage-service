package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestClientDTO;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.model.Client;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.updaterequestDTO.RequestClientDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ClientMapper {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public  abstract Client creationRequestClientDTOToClient(CreationRequestClientDTO clientDTO);
    public  abstract CreationRequestClientDTO clientToCreationRequestClientDTO(Client client);

    @Mapping(source = "appointmentsIDs", target = "appointments")
    public abstract  Client requestClientDTOToClient(RequestClientDTO clientDTO);

    @Mapping(source = "appointments", target = "appointmentsIDs")
    public  abstract RequestClientDTO clientToRequestClientDTO(Client client);

    @Mapping(source = "appointmentsIDs", target = "appointments")
    @Mapping(source = "role", target = "role")
    public  abstract Client responseClientDTOToClient(ResponseClientDTO clientDTO);

    @Mapping(source = "appointments", target = "appointmentsIDs")
    @Mapping(source = "role", target = "role")
    public  abstract ResponseClientDTO clientToResponseClientDTO(Client client);

    protected String mapRoleToString(Role role){
        return role != null ? role.name() : null;
    }

    protected Role mapStringToRole(String role){
        return role != null ? Role.valueOf(role) : null;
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
