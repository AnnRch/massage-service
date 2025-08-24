package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.service.SalonService;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salons")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = "http://localhost:3000")
public class SalonController {

    private final SalonService salonService;

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping
    public ResponseEntity<List<ResponseSalonDTO>> getAll() {
        return ResponseEntity.ok(salonService.getAllSalons());
    }

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping("/paginated")
    public Page<ResponseSalonDTO> getAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        return salonService.getAll(page,size,sortBy,direction);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping("/{id}")
    public ResponseSalonDTO getSalonById(@PathVariable("id") Long id) {
        return salonService.getSalonById(id);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping("/{id}/cabinets")
    public ResponseEntity<List<ResponseCabinetDTO>> getCabinetsById(@PathVariable("id") Long id) {

        if (id == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);

        List<ResponseCabinetDTO> cabinets = salonService.getCabinetsBySalonId(id);
        return cabinets.isEmpty()
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body(null)
                : ResponseEntity.ok(cabinets);
    }


    @GetMapping("/{id}/cabinets/{cabinetId}")
    public ResponseCabinetDTO getCabinetById(@PathVariable("cabinetId") Long cabinetId) {
        return salonService.getCabinetById(cabinetId);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @GetMapping("/{id}/masters")
    public ResponseEntity<List<ResponseMasterDTO>> getMastersById(@PathVariable("id") Long id) {
        if (id == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);

        List<ResponseMasterDTO> masters = salonService.getMastersBySalonId(id);
        return masters.isEmpty()
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body(null)
                : ResponseEntity.ok(masters);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{salonId}/masters/add/{masterEmail:.+}")
    public ResponseSalonDTO addMaserToSalon(
            @PathVariable("salonId") Long salonId,
            @PathVariable("masterEmail") String masterEmail
    ) {

        return salonService.addMasterToSalon(salonId, masterEmail);
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{salonId}/cabinets/add/{cabinetId}")
    public ResponseSalonDTO addCabinetToSalon(
            @PathVariable("salonId") Long salonId,
            @PathVariable("cabinetId") Long cabinetId
    ) {
        return salonService.addCabinetToSalon(salonId, cabinetId);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{salonId}/masters/delete/{masterEmail:.+}")
    public ResponseSalonDTO deleteMasterFromSalon(
            @PathVariable("salonId") Long salonId,
            @PathVariable("masterEmail") String masterEmail
    ) {
        return salonService.deleteMasterFromSalon(salonId, masterEmail);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{salonId}/cabinets/delete/{cabinetId}")
    public ResponseSalonDTO deleteCabinetFromSalon(
            @PathVariable("salonId") Long salonId,
            @PathVariable("cabinetId") Long cabinetId
    ) {
        return salonService.deleteCabinetFromSalon(salonId, cabinetId);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseSalonDTO createSalon(@RequestBody CreationSalonDTO salonDTO) {
        return salonService.createSalon(salonDTO);
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/update/{id}")
    public ResponseSalonDTO updateSalonById(
            @PathVariable("id") Long id,
            @RequestBody RequestSalonDTO salonDTO
            ){
        return salonService.updateSalonById(id, salonDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public void deleteSalonById(@PathVariable("id") Long id){
        salonService.deleteSalonById(id);
    }
}
