package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.MassageService;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/massages")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = "http://localhost:3000")
public class MassageController {

    private final MassageService massageService;

    @GetMapping
    public List<ResponseMassageDTO> getAll(){
        return massageService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseMassageDTO getMassageById(@PathVariable("id") Long id){
        return massageService.getMassageById(id);
    }

    @GetMapping("/{massageId}/masters")
    public List<ResponseMasterDTO> getMastersByMassageId(
            @PathVariable("massageId") Long massageId){
        return massageService.getMastersByMassageId(massageId);
    }

    @GetMapping("/salons")
    public ResponseEntity<Map<String, Set<ResponseSalonDTO>>> getSalonsByMassageName(
            @RequestParam("massageName") String massageName){

        Map<String, Set<ResponseSalonDTO>> resMap = massageService.getSalonsByMassageName(massageName);
        return resMap.isEmpty()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null)
                : ResponseEntity.ok(resMap);
    }



    @GetMapping("/masters")
    public ResponseEntity<Map<String,List<ResponseMasterDTO>>> getMastersByMassage(
            @RequestParam("massageName") String massageName
    ){
        Map<String, List<ResponseMasterDTO>> map = massageService.getMastersByMassage(massageName);
        return map.isEmpty()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null)
                : ResponseEntity.ok(map);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ResponseMassageDTO>> getAllByBodyPart(
            @RequestParam("bodyPart") String bodyPart){

        List<ResponseMassageDTO> resList = massageService.getAllMassagesByBodyPart(bodyPart);
        return resList.isEmpty()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null)
                : ResponseEntity.ok(resList);
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseMassageDTO createMassage(@RequestBody CreationRequestMassageDTO massageDTO){
        return massageService.createMassage(massageDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update/{id}")
    public ResponseMassageDTO updateMassage(
            @PathVariable("id") Long id,
            @RequestBody RequestMassageDTO massageDTO

    ){
        return massageService.updateMassageById(id, massageDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/update/{id}")
    public ResponseMassageDTO updateMassageById(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> updates
            ){
        return massageService.updateMassageById(id, updates);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMassageById(@PathVariable("id") Long id){
        massageService.deleteMassageById(id);

        return massageService.getMassageById(id) == null
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error while deleting");
    }
}
