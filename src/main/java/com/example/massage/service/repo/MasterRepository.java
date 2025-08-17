package com.example.massage.service.repo;

import com.example.massage.service.model.Master;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MasterRepository extends JpaRepository<Master, Long> {

    Master findByPhone(String phone);
    Master findByEmail(String email);
//    List<Master> findAllByMassageName(String massageName);
}
