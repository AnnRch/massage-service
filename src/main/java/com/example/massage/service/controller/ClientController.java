package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationRequestClientDTO;
import com.example.massage.service.model.CustomUserDetails;
import com.example.massage.service.model.User;
import com.example.massage.service.repo.ClientRepository;
import com.example.massage.service.repo.UserRepository;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.service.ClientService;
import com.example.massage.service.updaterequestDTO.RequestClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@EnableMethodSecurity
@CrossOrigin(origins = "http://localhost:3000")
public class ClientController {

    private final ClientService clientService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<ResponseClientDTO>> getAllClients(){
        return ResponseEntity.ok().body(clientService.getAllClients());
    }

    @GetMapping("/{email}")
    public ResponseClientDTO getClientByEmail(@PathVariable("email") String clientEmail){
        return clientService.getClientByEmail(clientEmail);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseClientDTO createClient(@RequestBody CreationRequestClientDTO clientDTO){
            return clientService.createClient(clientDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<ResponseClientDTO> updateClientByEmailOrPhone(
            @RequestParam String filter,
            @RequestBody RequestClientDTO clientDTO){

        ResponseClientDTO responseClientDTO = null;
        if(filter.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            responseClientDTO = clientService.updateClientByEmail(filter, clientDTO);
        }
        else if(filter.matches("\\\\d{10}|(?:\\\\d{3}-){2}\\\\d{4}|\\\\(\\\\d{3}\\\\)\\\\d{3}-?\\\\d{4}")){
            responseClientDTO = clientService.updateClientByPhone(filter, clientDTO);
        }

        return responseClientDTO != null
                ? ResponseEntity.status(HttpStatus.OK).body(responseClientDTO)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/delete/{email:.+}")
    public ResponseEntity<String> deleteClientByEmail(@PathVariable("email") String email){
        return clientService.deleteClientByEmail(email)
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("Deleted successfully!")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error has been occurred");
    }

    @PreAuthorize("hasRole('ROLE_USER')")
    @PatchMapping("/update/{email}")
    public ResponseClientDTO partialUpdate(
            @PathVariable("email") String email,
            @RequestBody Map<String, Object> updates,
            @AuthenticationPrincipal UserDetails userDetails
            ){

        String currentUser = userDetails.getUsername();
        User userToUpdate = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(userToUpdate == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        if(!userToUpdate.getName().equals(currentUser)){
            throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return clientService.partialUpdate(email, updates);
    }

}
