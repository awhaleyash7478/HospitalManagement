package com.example.hospitalManagement.services.doctor;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jdk.jfr.Timestamp;
import lombok.Data;

import java.time.LocalTime;

@Entity
@Data
public class DoctorScheduleEntity {
    @Id

    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long scheduleId;
    public enum WeekDay
    {
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY
    }
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Week day cannot be null")
        private WeekDay weekDay;


    private LocalTime startTime;

    private LocalTime endTime;
    @ManyToOne
            @JoinColumn(name = "doctor_id")
    DoctorEntity doctor;
    @Positive(message = "Invalid time")

    private Long drAppTime;
}
