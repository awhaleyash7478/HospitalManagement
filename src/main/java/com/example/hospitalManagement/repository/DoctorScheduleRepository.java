package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.services.doctor.DoctorScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorScheduleRepository extends JpaRepository<DoctorScheduleEntity,Long> {
}
