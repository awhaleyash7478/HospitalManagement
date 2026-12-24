package com.example.hospitalManagement.services.department;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.apache.logging.log4j.message.Message;

@Entity
@Data
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentID;
    @NotBlank(message = "Department name cannot be blank")
private String departmentName;
    public enum DepartmentStatus
    {
        ACTIVATE,
        DEACTIVATE

    }
    @Enumerated(EnumType.STRING)

private DepartmentStatus departmentStatus;
}
