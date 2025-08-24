package com.example.massage.service.controller;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.model.Admin;
import com.example.massage.service.model.User;
import com.example.massage.service.repo.AdminRepository;
import com.example.massage.service.repo.UserRepository;
import com.example.massage.service.responseDTO.ResponseAdminDTO;
import com.example.massage.service.service.AdminService;
import com.example.massage.service.service.impl.AdminServiceImpl;
import com.example.massage.service.updaterequestDTO.RequestAdminDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.regex.Pattern;

@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final AdminService adminService;
    private final AdminRepository adminRepository;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<ResponseAdminDTO>> getAllAdmins(){
        return ResponseEntity.ok(adminService.getAllAdmins());
    }


    @PostMapping("/create")
    public ResponseEntity<ResponseAdminDTO> createAdmin(@RequestBody CreationRequestAdminDTO adminDTO){
        //mappers need here!!!
        ResponseAdminDTO responseAdminDTO = adminService.createAdmin(adminDTO);
        return responseAdminDTO != null
                ? ResponseEntity.status(HttpStatus.CREATED).body(responseAdminDTO)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);

        //alternative way
        //return ResponseEntity.created(URI.create("/admins/" + responseAdminDTO.getId())).body(responseAdminDTO);
    }

    @GetMapping("/{email:.+}")
    public ResponseAdminDTO getAdminByEmail(@PathVariable("email") String email){
        return adminService.getAdminByEmail(email);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/update/{email:.+}")
    public ResponseEntity<ResponseAdminDTO> updateAdminByEmail(
            @PathVariable String email,
            @RequestBody RequestAdminDTO adminDTO,
            @AuthenticationPrincipal UserDetails userDetails
            ){

        User userToUpdate = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(userToUpdate == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        if(!userToUpdate.getName().equals(userDetails.getUsername())){
            throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        ResponseAdminDTO responseAdminDTO = adminService.updateAdminByEmail(email, adminDTO);

        return responseAdminDTO != null
                ? ResponseEntity.status(HttpStatus.OK).body(responseAdminDTO)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }


    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteAdminByEmailOrPhone(
            @RequestParam String filter,
            @AuthenticationPrincipal UserDetails userDetails
    ){

        User userToDelete = userRepository.findByEmail(filter)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(userToDelete == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        if(!userToDelete.getName().equals(userDetails.getUsername())){
            throw  new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }

        return adminService.deleteAdminByEmail(filter)
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("deleted successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("bad request, action wasn't performed!");
    }
}
