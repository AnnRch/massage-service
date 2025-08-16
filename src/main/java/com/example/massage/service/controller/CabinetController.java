package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationRequestCabinetDTO;
import com.example.massage.service.repo.CabinetRepository;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.CabinetService;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cabinets")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = "http://localhost:3000")
public class CabinetController {

    private final CabinetService cabinetService;
    private final CabinetRepository cabinetRepository;

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping
    public List<ResponseCabinetDTO> getAll(){
        return cabinetService.getAll();
    }


    @GetMapping("/{id}")
    public ResponseCabinetDTO getCabinetById(@PathVariable("id") Long id){
        return cabinetService.getCabinetById(id);
    }

    @GetMapping("/{id}/salons")
    public ResponseSalonDTO getCabinetsBySalonId(@PathVariable("id") Long id){
        return cabinetService.getSalonByCabinetId(id);
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseCabinetDTO createCabinet(@RequestBody CreationRequestCabinetDTO cabinetDTO){
        return cabinetService.createCabinet(cabinetDTO);
   }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
   @PatchMapping("/update/{id}")
   public ResponseCabinetDTO updateCabinetById(
           @PathVariable("id") Long id,
           @RequestBody RequestCabinetDTO cabinetDTO
           ){
    return cabinetService.updateCabinetById(id, cabinetDTO);
   }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<String> deleteCabinetById(@PathVariable("id") Long id){
        cabinetService.deleteCabinetById(id);
        return cabinetRepository.findById(id).isPresent()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error has been occurred while deleting")
                : ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully");
   }
}
