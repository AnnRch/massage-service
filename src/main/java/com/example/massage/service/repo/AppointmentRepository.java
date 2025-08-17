package com.example.massage.service.repo;

import com.example.massage.service.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findAllByDate(LocalDate date);
    List<Appointment> findAllBySalonIdAndMasterEmailAndDate(Long salonId, String masterEmail, LocalDate date);
}
