package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.model.*;
import com.example.massage.service.repo.AppointmentRepository;
import com.example.massage.service.repo.MassageRepository;
import com.example.massage.service.repo.MasterRepository;
import com.example.massage.service.repo.SalonRepository;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.service.MasterService;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class MassageMapper {

   @Autowired
   private MasterRepository masterRepository;

   @Autowired
   private SalonRepository salonRepository;

   @Autowired
   private AppointmentRepository appointmentRepository;

   public abstract Massage creationRequestMassageDTOToMassage(CreationRequestMassageDTO massageDTO);
   public abstract CreationRequestMassageDTO massageToCreationRequestMassageDTO(Massage massage);

   @Mapping(source = "mastersIDs", target = "masters")
//   @Mapping(source = "appointmentsIDs", target = "appointments")
   public abstract Massage requestMassageDTOToMassage(RequestMassageDTO massageDTO);


   @Mapping(source = "masters", target = "mastersIDs")
//   @Mapping(source = "appointments", target = "appointmentsIDs")
   public  abstract RequestMassageDTO massageToRequestMassageDTO(Massage massage);


   @Mapping(source = "mastersNames", target = "masters")
//   @Mapping(source = "appointmentsIDs", target = "appointments")
   public  abstract Massage responseMassageDTOToMassage(ResponseMassageDTO massageDTO);


   @Mapping(source = "masters", target = "mastersNames")
   public abstract ResponseMassageDTO massageToResponseMassageDTO(Massage massage);

   protected List<Master> mapMastersIDsToMasters(List<Long> mastersIDs){
      if(mastersIDs == null)
         return null;

      return mastersIDs.stream()
              .map(mastersID -> masterRepository.findById(mastersID).orElse(null))
              .toList();
   }

   protected List<Long> mapMastersToMastersIDs(List<Master> masters){
      if(masters == null)
         return null;
      return masters.stream()
              .map(User::getId)
              .toList();
   }

   protected List<String> mapMastersToMastersNames(List<Master> masters){
      if(masters == null)
         return null;
      return masters.stream()
              .map(master -> master.getName().concat(" , " + master.getEmail()))
              .toList();
   }


   protected List<Master> mapMastersNamesToMasters(List<String> names){
      if(names == null)
         return null;
      return names.stream()
              .map(name -> name.substring(name.indexOf(',') + 1))
              .map(email -> masterRepository.findByEmail(email))
              .toList();
   }
}
