package com.example.hospitalManagement.services.patient;

import com.example.hospitalManagement.exceptions.PatientNotFoundException;
import com.example.hospitalManagement.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Service
public class PatientManagement {
    PatientRepository patientRepository;
 public PatientManagement(PatientRepository patientRepository)
 {
     this.patientRepository=patientRepository;
 }
    public String registerPatient(PatientEntity patientEntity)
    {
        patientRepository.save(patientEntity);

        return "Patient registered successfully";
    }

    public String updatePatientDetails(Long patientId,PatientEntity patientEntity)
    {
        PatientEntity existingPatient = searchPatient(patientId);

        existingPatient.setPatient_name(patientEntity.getPatient_name());
        existingPatient.setDob(patientEntity.getDob());
        existingPatient.setGender(patientEntity.getGender());
        existingPatient.setContactNo(patientEntity.getContactNo());
        existingPatient.setEmail(patientEntity.getEmail());
        existingPatient.setAddress(patientEntity.getAddress());
        existingPatient.setBloodGroup(patientEntity.getBloodGroup());

        patientRepository.save(existingPatient);
        return "Patient updated successfully";
    }
    public PatientEntity searchPatient(Long patientId)
    {
        return patientRepository.findById(patientId).orElseThrow(()->new PatientNotFoundException("Patient not found") );
    }
    public String deletePatientById(@PathVariable Long patientId)
    {
        searchPatient(patientId);
        patientRepository.deleteById(patientId);
        return "Patient deleted successfully";
    }
}
