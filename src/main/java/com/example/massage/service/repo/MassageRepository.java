package com.example.massage.service.repo;

import com.example.massage.service.model.Massage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MassageRepository extends JpaRepository<Massage, Long> {
    List<Massage> findAllByName(String name);
    Massage findByName(String name);
}
