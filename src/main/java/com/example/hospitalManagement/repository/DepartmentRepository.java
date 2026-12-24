package com.example.hospitalManagement.repository;

import com.example.hospitalManagement.services.department.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity,Long> {
    DepartmentEntity findByDepartmentName(String depName);
}
