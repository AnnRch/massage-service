package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.model.Admin;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.responseDTO.ResponseAdminDTO;
import com.example.massage.service.updaterequestDTO.RequestAdminDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class AdminMapper {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public abstract Admin creationRequestAdminDTOToAdmin(CreationRequestAdminDTO adminDTO);
    public  abstract CreationRequestAdminDTO adminToCreationRequestAdminDTO(Admin admin);

    @Mapping(source = "appointmentsIDs", target = "appointments")
    public abstract Admin requestAdminDTOToAdmin(RequestAdminDTO adminDTO);

    @Mapping(source = "appointments", target = "appointmentsIDs")
    public abstract RequestAdminDTO adminToRequestAdminDTO(Admin admin);

    @Mapping(source = "appointmentsIDs", target = "appointments")
    @Mapping(source = "role", target = "role")
    public abstract Admin responseAdminDTOToAdmin(ResponseAdminDTO adminDTO);

    @Mapping(source = "appointments", target = "appointmentsIDs")
    @Mapping(source = "role", target = "role")
    public  abstract ResponseAdminDTO adminToResponseAdminDTO(Admin admin);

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

    protected List<Appointment> mapAppointmentsIDToAppointments(List<Long> appointmentsIDs){
        if(appointmentsIDs == null)
            return null;
        return appointmentsIDs.stream()
                .map(appointmentID -> appointmentRepository.findById(appointmentID).orElse(null))
                .toList();
    }
}
