package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationMasterDTO;
import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.model.Master;
import com.example.massage.service.model.User;
import com.example.massage.service.repo.UserRepository;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.service.MasterService;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import com.example.massage.service.updaterequestDTO.RequestMasterDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/masters")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = "http://localhost:3000")
public class MasterController {

    private final MasterService masterService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<ResponseMasterDTO>> getAllMasters(){
        List<ResponseMasterDTO> masters = masterService.getAllMasters();
        return masters.isEmpty()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null)
                : ResponseEntity.ok(masters);
    }

    @GetMapping("/{email}")
    public ResponseMasterDTO getMasterByEmail(@PathVariable("email") String email){
        return masterService.getMasterByEmail(email);
    }

    @GetMapping("/{email}/massages")
    public List<ResponseMassageDTO> getMassagesByMasterEmail(@PathVariable("email") String email){
        return masterService.getMassagesByMasterEmail(email);
    }

    @GetMapping("/massageNames")
    public ResponseEntity<List<ResponseMasterDTO>> getMastersByMassageName(@RequestParam ("names") List<String> names) {
        List<ResponseMasterDTO> masters = masterService.getMastersByMassagesNames(names);
        System.out.println(masters);
        return masters.isEmpty()
                ? ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null)
                : ResponseEntity.ok(masters);
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<ResponseMasterDTO> createMaster(@RequestBody CreationMasterDTO masterDTO) {
        System.out.println("from controller " + masterDTO);
        ResponseMasterDTO responseMasterDTO = masterService.createMaster(masterDTO);
        System.out.println("responseMaster = " + responseMasterDTO);
        return responseMasterDTO != null
                ? ResponseEntity.status(HttpStatus.CREATED).body(responseMasterDTO)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);

//          return ResponseEntity.created(URI.create("/maters/" + responseMasterDTO.getId())).body(responseMasterDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<ResponseMasterDTO> updateMasterByEmailOrPhone(
            @RequestParam String filter, @RequestBody RequestMasterDTO masterDTO
    ) {

        ResponseMasterDTO responseMasterDTO = null;
        if (filter.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            responseMasterDTO = masterService.updateMasterByEmail(filter, masterDTO);
        } else if (filter.matches("\\\\d{10}|(?:\\\\d{3}-){2}\\\\d{4}|\\\\(\\\\d{3}\\\\)\\\\d{3}-?\\\\d{4}")) {
            responseMasterDTO = masterService.updateMasterByPhone(filter, masterDTO);
        }

        return responseMasterDTO != null
                ? ResponseEntity.status(HttpStatus.OK).body(responseMasterDTO)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteMasterByEmailOrPhone(
            @RequestParam String filter,
            @RequestBody RequestMasterDTO masterDTO
    )
    {
        boolean deleted = false;
        if (filter.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            deleted = masterService.deleteMasterByEmail(filter);
        }

        else if (filter.matches("\\\\d{10}|(?:\\\\d{3}-){2}\\\\d{4}|\\\\(\\\\d{3}\\\\)\\\\d{3}-?\\\\d{4}")){
            deleted = masterService.deleteMasterByPhone(filter);
    }
        return deleted
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error had been occurred while deleting");
    }


    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    @PatchMapping("/{masterEmail:.+}/massages/add/{massageId}")
    public  ResponseMasterDTO addMassageToMaster(
            @PathVariable("masterEmail") String masterEmail,
            @PathVariable("massageId") Long massageId,
            @AuthenticationPrincipal UserDetails userDetails
            ){

        User userToUpdate = userRepository.findByEmail(masterEmail);

        if(userToUpdate == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        if(!userToUpdate.getName().equals(userDetails.getUsername())){
            throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return masterService.addMassageToMaster(masterEmail, massageId);
  }


  @PreAuthorize("hasRole('ROLE_ADMIN')")
@PatchMapping("/{masterEmail:.+}/massages/delete/{massageId}")
public ResponseMasterDTO deleteMassageFromMaster(
        @PathVariable("masterEmail") String masterEmail,
        @PathVariable("massageId") Long massageId
        ){
    return masterService.deleteMassageFromMaster(masterEmail, massageId);
}

@PreAuthorize("hasRole('ROLE_USER')")
  @PatchMapping("/update/partial/{email:.+}")
  public ResponseMasterDTO updateMasterByEmail(
          @PathVariable("email") String email,
          @RequestBody RequestMasterDTO masterDTO,
          @AuthenticationPrincipal UserDetails userDetails
          ){

    String currentUser = userDetails.getUsername();
    User userToUpdate = userRepository.findByEmail(email);

    if(userToUpdate == null)
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);

    if(!userToUpdate.getName().equals(currentUser)){
        throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
    }

    return masterService.updateMasterByEmail(email, masterDTO);
  }


  @PreAuthorize("hasRole('ROLE_USER')")
  @PatchMapping("/update/{email:.+}")
  public ResponseMasterDTO partialUpdateByEmail(
          @PathVariable("email") String email,
          @RequestBody Map<String, Object> updates,
          @AuthenticationPrincipal UserDetails userDetails
          ){

      String currentUser = userDetails.getUsername();
      User userToUpdate = userRepository.findByEmail(email);

      if(userToUpdate == null)
          throw new ResponseStatusException(HttpStatus.NOT_FOUND);

      if(!userToUpdate.getName().equals(currentUser)){
          throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
      }

        return masterService.partialUpdateByEmail(email, updates);
  }

  @PreAuthorize("hasRole('ROLE_ADMIN')")
  @DeleteMapping("/delete/{email:.+}")
  public ResponseEntity<String> deleteMasterByEmail(@PathVariable("email") String email){
        return masterService.deleteMasterByEmail(email)
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error while deleting");
  }

}
