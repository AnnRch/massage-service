package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface MassageService {
    List<ResponseMassageDTO> getAll();
    ResponseMassageDTO getMassageById(Long id);
    Map<String, Set<ResponseSalonDTO>> getSalonsByMassageName(String name);
    Map<String,List<ResponseMasterDTO>> getMastersByMassage(String name);
    List<ResponseMassageDTO> getAllMassagesByBodyPart(String bodyPart);

    List<ResponseMasterDTO> getMastersByMassageId(Long id);

    ResponseMassageDTO createMassage(CreationRequestMassageDTO massageDTO);

    ResponseMassageDTO updateMassageById(Long id, Map<String, String> updates);
    ResponseMassageDTO updateMassageById(Long id, RequestMassageDTO massageDTO);
    void deleteMassageById(Long id);

}
