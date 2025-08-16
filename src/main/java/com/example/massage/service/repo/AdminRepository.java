package com.example.massage.service.repo;

import com.example.massage.service.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByPhone(String phone);
    Admin findByEmail(String email);
}
