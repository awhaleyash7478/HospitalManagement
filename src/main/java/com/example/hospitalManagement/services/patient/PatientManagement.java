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
        PatientEntity patientEntity1=allInOneSearch(patientEntity.getPatientName());
        if(patientEntity1!=null)
        {
            return "Patient already exist";

        }
        patientRepository.save(patientEntity);

        return "Patient registered successfully";
    }



    public String updatePatientDetails(Long patientId,PatientEntity patientEntity)
    {
        PatientEntity existingPatient = allInOneSearch(Long.toString(patientId));

        existingPatient.setPatientName(patientEntity.getPatientName());
        existingPatient.setDob(patientEntity.getDob());
        existingPatient.setGender(patientEntity.getGender());
        existingPatient.setContactNo(patientEntity.getContactNo());
        existingPatient.setEmail(patientEntity.getEmail());
        existingPatient.setAddress(patientEntity.getAddress());
        existingPatient.setBloodGroup(patientEntity.getBloodGroup());

        patientRepository.save(existingPatient);
        return "Patient updated successfully";
    }


    public String deletePatientById(@PathVariable Long patientId)
    {
       allInOneSearch(Long.toString(patientId));
        patientRepository.deleteById(patientId);
        return "Patient deleted successfully";
    }

    public PatientEntity allInOneSearch(String value){
        String searchValue=value.trim();
     String regex="^[6-9]\\d{9}$";
     if(value.matches(regex))
     {
         return patientRepository.findByContactNo(value).orElseThrow(()->new PatientNotFoundException("Patient not found for mob: "+value));


     }else if(value.matches("^[1-9][0-9]*$"))
     {
         return patientRepository.findById(Long.parseLong(value)).orElseThrow(()->
                 new PatientNotFoundException("Patient not found for id: "+value));

     }else
     {
         return patientRepository.findByPatientName(searchValue).orElseThrow(()->new PatientNotFoundException("Patient not found: "+value));

     }
    }
}
