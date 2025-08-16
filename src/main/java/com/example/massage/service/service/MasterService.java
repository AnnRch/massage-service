package com.example.massage.service.service;

import com.example.massage.service.creationrequestDTO.CreationMasterDTO;
import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import com.example.massage.service.updaterequestDTO.RequestMasterDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;

import java.util.List;
import java.util.Map;

public interface MasterService {

    ResponseMasterDTO getMasterByEmail(String email);

    List<ResponseMasterDTO> getAllMasters();

    ResponseMasterDTO addMassageToMaster(String email, Long id);
    ResponseMasterDTO deleteMassageFromMaster(String email, Long id);

    List<ResponseMassageDTO> getMassagesByMasterEmail(String email);
    List<ResponseMasterDTO> getMastersByMassage(String massageName);
    List<ResponseMasterDTO> getMastersByMassagesNames(List<String> names);

    ResponseMasterDTO createMaster(CreationMasterDTO masterDTO);


    ResponseMasterDTO updateMasterByEmail(String email, RequestMasterDTO masterDTO);
    ResponseMasterDTO updateMasterByPhone(String phone, RequestMasterDTO masterDTO);
    ResponseMasterDTO partialUpdateByEmail(String email, Map<String, Object> updates);

    boolean deleteMasterByEmail(String email);
    boolean deleteMasterByPhone(String phone);
}
