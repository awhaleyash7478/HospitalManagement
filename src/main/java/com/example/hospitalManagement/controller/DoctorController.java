package com.example.hospitalManagement.controller;

import com.example.hospitalManagement.services.doctor.DoctorEntity;
import com.example.hospitalManagement.services.doctor.DoctorManagement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    DoctorManagement doctorManagement;
    @PostMapping
    public String registerDoctor(@Valid @RequestBody DoctorEntity doctorEntity)
    {
        return doctorManagement.registerDoctor(doctorEntity);
    }
    @PutMapping
    public String updateDoctor(@Valid @RequestBody DoctorEntity doctorEntity)
    {
        return doctorManagement.updateDoctorInfo(doctorEntity);
    }

    @GetMapping("/{doctorName}")
    public Optional<DoctorEntity> getDoctorByname(@PathVariable String doctorName)
    {
        return doctorManagement.searchDoctorByName(doctorName);
    }
    @GetMapping("/filter/{department}")
    public Optional<List<DoctorEntity>> filterDoctorByDepartment(@PathVariable String department)
    {
        return doctorManagement.filterByDepartment(department);
    }
    @PutMapping("/status")
    public String updateDoctorStatus( @RequestParam("doctorName") String docName,  @RequestParam("doctorStatus") DoctorEntity.DoctorStatus status)
    {
        return doctorManagement.changeDoctorStatus(docName,status);
    }
    @GetMapping
    public List<DoctorEntity>viewAllDoctors()
    {
        return doctorManagement.viewAllDoctors();
    }
    @DeleteMapping("/{drId}")
    public String deleteDoctor(@PathVariable Long drId)
    {
        return doctorManagement.deleteDoctor(drId);
    }
}
