package com.example.massage.service.repo;

import com.example.massage.service.model.Salon;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalonRepository extends JpaRepository<Salon, Long> {
}
