package com.example.hospitalManagement.services.doctor;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class DoctorEntity {

            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long  doctorID;
    @NotBlank(message = "Name cannot be blank")
    private String fullName;
    @NotBlank(message = "Specialization cannot be blank")
    private String specialization;
    @NotBlank(message = "Department cannot be blank")

    private String department;
    @NotBlank(message = "Phone number cannot be blank")
    private String contactNumber;
    @Email
    private String email;
    @Positive(message = "Invalid Consultation fees")
    private Double consultationfee;
    @PositiveOrZero(message = "Invalid experience")

  private Double  experience;
         public enum DoctorStatus
         {
             ACTIVE,
             INACTIVE
         }
         @Enumerated(EnumType.STRING)
    private DoctorStatus doctorStatus;
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DoctorScheduleEntity> schedules;
}
