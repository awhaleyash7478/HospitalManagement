package com.example.hospitalManagement.controller;

import com.example.hospitalManagement.services.department.DepartmentEntity;
import com.example.hospitalManagement.services.department.DepartmentManagement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
   DepartmentManagement departmentManagement;
    @PostMapping
    public String createDepartment(@Valid  @RequestBody DepartmentEntity departmentEntity)
    {
        return departmentManagement.createDepartment(departmentEntity);
    }
    @PutMapping("/{depName}")
    public HashMap updateDepartment(@Valid @PathVariable String depName, @RequestBody  DepartmentEntity departmentEntity)
    {
        return departmentManagement.updateDepartment(depName,departmentEntity);
    }
    @GetMapping
    public List viewAllDepartments()

    {
        return departmentManagement.viewAllDepartments();
    }
    @PutMapping("/status")
    public String changeDepStatus(@Valid @RequestParam ("departmentStatus")DepartmentEntity.DepartmentStatus status, @RequestParam ("departmentName")String depName )
    {
        return departmentManagement.managesDepartmentStatus(status,depName);
    }


}
