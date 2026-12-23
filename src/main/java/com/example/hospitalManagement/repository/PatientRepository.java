package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.services.patient.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity,Long> {

}
