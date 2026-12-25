package com.example.hospitalManagement.services.doctor;

import com.example.hospitalManagement.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
//TODO:View doctor's appointments.
@Service
public class DoctorManagement {
    private DoctorRepository doctorRepository;
    public DoctorManagement(DoctorRepository doctorRepository)
    {
        this.doctorRepository=doctorRepository;


    }
    @Transactional
    public String registerDoctor(DoctorEntity doctorEntity)
    {
        String fullName=doctorEntity.getFullName();
           if(doctorRepository.existsByFullName(fullName))
           {
               return "Doctor is already registered";

           }else

           {
               doctorRepository.save(doctorEntity);
               return "Doctor registered Successfully";
           }



    }
    @Transactional
    public String updateDoctorInfo(DoctorEntity doctorEntity)
    {
        String fullName=doctorEntity.getFullName();
        if(doctorRepository.existsByFullName(fullName))
        {
            DoctorEntity doctorEntity1=doctorRepository.searchByFullName(fullName);

            doctorEntity1.setFullName(doctorEntity.getFullName());
            doctorEntity1.setConsultationfee(doctorEntity.getConsultationfee());
            doctorEntity1.setDepartment(doctorEntity.getDepartment());
            doctorEntity1.setContactNumber(doctorEntity.getContactNumber());
            doctorEntity1.setExperience(doctorEntity.getExperience());
            doctorEntity1.setSpecialization(doctorEntity.getSpecialization());
            doctorEntity1.setDoctorStatus(doctorEntity.getDoctorStatus());
            doctorEntity1.setEmail(doctorEntity.getEmail());
            doctorRepository.save(doctorEntity1);
            return "Doctor updated successfully";


        }else
        {
            return "Doctor "+fullName+"not exists";
        }
    }

    public Optional<DoctorEntity> searchDoctorByName(String fullName)
    {
       return Optional.of(Optional.ofNullable(
               doctorRepository.searchByFullName(fullName)
       ).orElseThrow(() -> new RuntimeException("Doctor not found")));

    }
    public Optional<List<DoctorEntity>> filterByDepartment(String department)
    {
       return Optional.of(Optional.ofNullable(doctorRepository.findByDepartment(department))
               .filter(list -> !list.isEmpty())
               .orElseThrow(() -> new RuntimeException("No results")));
    }

    public String changeDoctorStatus(String doctorName, DoctorEntity.DoctorStatus doctorStatus)
    {
        if(doctorRepository.existsByFullName(doctorName))
        {
            DoctorEntity doctorEntity=doctorRepository.searchByFullName(doctorName);
            doctorEntity.setDoctorStatus(doctorStatus);
            doctorRepository.save(doctorEntity);
            return "Doctor status updated successfully";
        }else
        {
            return "No Doctor exist with name: "+doctorName;
        }

    }
    public List<DoctorEntity>viewAllDoctors()

    {
        return doctorRepository.findAll();
    }

    public String deleteDoctor(Long drId) {
        if(doctorRepository.existsById(drId)) {
            doctorRepository.deleteById(drId);
            return "Dr deleted Successfully";
        }else
        {
            return "Dr not Exists";
        }

    }
}
