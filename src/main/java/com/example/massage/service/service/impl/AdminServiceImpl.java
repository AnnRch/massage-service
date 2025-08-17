package com.example.massage.service.service.impl;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.mappers.AdminMapper;
import com.example.massage.service.model.Admin;
import com.example.massage.service.model.enums.Role;
import com.example.massage.service.repo.AdminRepository;
import com.example.massage.service.responseDTO.ResponseAdminDTO;
import com.example.massage.service.service.AdminService;
import com.example.massage.service.updaterequestDTO.RequestAdminDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;
    private final BCryptPasswordEncoder passwordEncoder;


    @Override
    public List<ResponseAdminDTO> getAllAdmins() {
        return adminRepository.findAll().stream()
                .map(adminMapper::adminToResponseAdminDTO)
                .toList();
    }

    @Override
    public ResponseAdminDTO getAdminByEmail(String email) {
        return adminMapper.adminToResponseAdminDTO(adminRepository.findByEmail(email));
    }

    @Override
    public ResponseAdminDTO createAdmin(CreationRequestAdminDTO adminDTO) {
        Admin existingAdmin = adminRepository.findByEmail(adminDTO.getEmail());
        if(existingAdmin == null){
            existingAdmin = Admin.adminBuilder()
                    .whatsApp(adminDTO.getWhatsApp())
                    .password(passwordEncoder.encode(adminDTO.getPassword()))
                    .name(adminDTO.getName())
                    .gender(adminDTO.getGender())
                    .phone(adminDTO.getPhone())
                    .email(adminDTO.getEmail())
                    .role(Role.ADMIN)
                    .build();

            return adminMapper.adminToResponseAdminDTO(adminRepository.save(existingAdmin));
        }
        return null;
    }

    @Override
    public ResponseAdminDTO updateAdminByEmail(String email, RequestAdminDTO adminDTO) {
        Admin existingAdmin = adminRepository.findByEmail(email);
        if(existingAdmin != null){
            if(adminDTO.getEmail() != null){
                existingAdmin.setEmail(adminDTO.getEmail());
            }

            if(adminDTO.getName() != null){
                existingAdmin.setName(adminDTO.getName());
            }

            if(adminDTO.getPassword() != null){
                existingAdmin.setPassword(adminDTO.getPassword());
            }

           if(adminDTO.getPhone() != null){
               existingAdmin.setPhone(adminDTO.getPhone());
           }


           if(adminDTO.getWhatsApp() != null){
               existingAdmin.setWhatsApp(adminDTO.getWhatsApp());
           }

//            adminRepository.save(existingAdmin);
            return adminMapper.adminToResponseAdminDTO( adminRepository.save(existingAdmin));
        }

        return null;
    }

    @Override
    public ResponseAdminDTO partialUpdateByEmail(String email, Map<String, Object> updates) {
        if(email == null)
            return null;
        Admin currentAdmin = adminRepository.findByEmail(email);
        if(currentAdmin != null){
            updates.forEach((key, value) -> {
                switch (key){
                    case "name" -> currentAdmin.setName((String) value);
                    case "email" -> currentAdmin.setEmail((String) value);
                    case "password" -> currentAdmin.setPassword((String) value);
                    case "phone" -> currentAdmin.setPhone((String) value);
                    case "whatsApp" -> currentAdmin.setWhatsApp((String) value);
                }
            });
            return adminMapper.adminToResponseAdminDTO(adminRepository.save(currentAdmin));
        }
        return null;
    }

    @Override
    public boolean deleteAdminByEmail(String email) {
        if(email != null){
            Admin existingAdmin = adminRepository.findByEmail(email);
            if(existingAdmin != null){
                adminRepository.deleteById(existingAdmin.getId());
                return true;
            }
        }

       return false;
    }
}
