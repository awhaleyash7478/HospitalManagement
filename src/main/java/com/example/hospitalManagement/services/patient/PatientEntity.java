package com.example.hospitalManagement.services.patient;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;


@Entity
@Data


public class PatientEntity {
    @Id
     @GeneratedValue (strategy = GenerationType.IDENTITY)
 private   Long  patientId;
    @NotBlank(message = "name cannot be empty")
    private String  patient_name;
    @NotNull(message = "Date of birth is required")
    @Past(message = "Dob should be in past")
    private LocalDate dob;

    public  enum Gendervalue {
     MALE,
     FEMALE
    }

    @Enumerated(EnumType.STRING)
    @NotNull(message = "gender cannot be empty")
    private  Gendervalue gender;
    @NotBlank(message = "contact number cannot be empty")
    private String contactNo;
    @Email


  private   String email;


   String  address;
 public enum BloodGroup {
  A_POSITIVE,
  A_NEGATIVE,
  B_POSITIVE,
  B_NEGATIVE,
  AB_POSITIVE,
  AB_NEGATIVE,
  O_POSITIVE,
  O_NEGATIVE
 }
 @Enumerated(EnumType.STRING)
         @NotNull(message = "blood group cannot be null")
   private  BloodGroup bloodGroup;



}
