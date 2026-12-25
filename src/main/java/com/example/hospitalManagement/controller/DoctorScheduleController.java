package com.example.hospitalManagement.controller;

import com.example.hospitalManagement.services.doctor.DoctorScheduleAndAvailabilityManagement;
import com.example.hospitalManagement.services.doctor.DoctorScheduleEntity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedule")
public class DoctorScheduleController {
@Autowired
    DoctorScheduleAndAvailabilityManagement doctorScheduleAndAvailabilityManagement;
@PostMapping("/{drId}")
    public String createDrSchedule(@Valid  @RequestBody DoctorScheduleEntity doctorScheduleEntity, @PathVariable Long drId)
    {
        return doctorScheduleAndAvailabilityManagement.createDoctorSchedule(doctorScheduleEntity,drId);
    }
}
