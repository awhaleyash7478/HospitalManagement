package com.example.hospitalManagement.services.doctor;

import com.example.hospitalManagement.repository.DoctorRepository;
import com.example.hospitalManagement.repository.DoctorScheduleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DoctorScheduleAndAvailabilityManagement {
    DoctorScheduleRepository doctorScheduleRepository;
    DoctorRepository doctorRepository;
    public DoctorScheduleAndAvailabilityManagement(DoctorRepository doctorRepository,DoctorScheduleRepository doctorScheduleRepository)
    {
        this.doctorScheduleRepository=doctorScheduleRepository;
        this.doctorRepository=doctorRepository;
    }
    @Transactional
    public String createDoctorSchedule(DoctorScheduleEntity doctorScheduleEntity,Long drId)
    {


            DoctorEntity doctorEntity=doctorRepository.findById(drId).orElseThrow(()->new RuntimeException("Doctor not exists pls register the dr first"));
           doctorScheduleEntity.setDoctor(doctorEntity);





            doctorScheduleRepository.save(doctorScheduleEntity);
            return "dr registered successfully";



    }

}
