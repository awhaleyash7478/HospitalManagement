package com.example.hospitalManagement.controller;

import com.example.hospitalManagement.repository.PatientRepository;
import com.example.hospitalManagement.services.patient.PatientEntity;
import com.example.hospitalManagement.services.patient.PatientManagement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patient")
public class PatientController {
    PatientManagement patientManagement;
    public PatientController(PatientManagement patientManagement)
    {
        this.patientManagement=patientManagement;
    }
    @PostMapping
    public String registerPatient(@Valid  @RequestBody PatientEntity patientEntity)
    {
        return patientManagement.registerPatient(patientEntity);
    }
    @PutMapping("/update/{patientId}")
    public String updatePatient( @Valid @PathVariable  Long patientId,@RequestBody PatientEntity patientEntity)
    {
        return patientManagement.updatePatientDetails(patientId,patientEntity);

    }

    @GetMapping("/search/{patientId}")
    public PatientEntity searchPatient(@PathVariable Long patientId)
    {
        return patientManagement.searchPatient(patientId);

    }
    @DeleteMapping("/delete/{patientId}")
    public String deletePatientById(@PathVariable Long patientId)
    {
        return patientManagement.deletePatientById(patientId);
    }
}
