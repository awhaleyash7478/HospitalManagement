package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.services.doctor.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity,Long> {

    boolean existsByFullName(String fullName);

    DoctorEntity searchByFullName(String fullName);

    List<DoctorEntity> findByDepartment(String department);

}
