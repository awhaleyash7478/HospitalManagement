package com.example.hospitalManagement.services.department;

import com.example.hospitalManagement.repository.DepartmentRepository;
import com.example.hospitalManagement.services.doctor.DoctorEntity;
import com.example.hospitalManagement.services.doctor.DoctorManagement;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service

public class DepartmentManagement {
    DepartmentRepository departmentRepository;
    DoctorManagement doctorManagement;
    public DepartmentManagement(DepartmentRepository departmentRepository,DoctorManagement doctorManagement)
    {
        this.departmentRepository=departmentRepository;
        this.doctorManagement=doctorManagement;
    }
    public String createDepartment(DepartmentEntity departmentEntity)
    {
        String depName=departmentEntity.getDepartmentName();
        if(findyByDepartmentName(depName)==true)
        {
         ;
            return "Department already exists";

        }

        departmentRepository.save(departmentEntity);
        return "Department created succesfully";
    }
    public HashMap<String ,DepartmentEntity>updateDepartment(String depName,DepartmentEntity departmentEntity)
    {
        HashMap<String,DepartmentEntity>response=new HashMap<>();

        if(findyByDepartmentName(depName)==false)
        {
             response.put("Department not exists",null);
            return response;

        }

            DepartmentEntity departmentEntity2=departmentRepository.findByDepartmentName(depName);

        departmentEntity2.setDepartmentStatus(departmentEntity.getDepartmentStatus());
        departmentEntity2.setDepartmentName(departmentEntity.getDepartmentName());





        DepartmentEntity departmentEntity1= departmentRepository.save(departmentEntity2);
        response.put("Department updated Successfully",departmentEntity1);
        return response;
    }
    public List<DepartmentEntity> viewAllDepartments()
    {

        return departmentRepository.findAll();
    }
    public Boolean findyByDepartmentName(String depName)
    {
        DepartmentEntity departmentEntity = new DepartmentEntity();
        departmentEntity = departmentRepository.findByDepartmentName(depName);
        if(departmentEntity!=null)
        {
            return true;
        }else
        {
            return false;
        }
    }
    public String managesDepartmentStatus(DepartmentEntity.DepartmentStatus status, String depName) {
        DepartmentEntity departmentEntity=departmentRepository.findByDepartmentName(depName);

        if (departmentEntity.getDepartmentStatus().equals(status)) {
            return depName + " Status is already: " + status;
        } else {

            departmentEntity.setDepartmentStatus(status);
            departmentRepository.save(departmentEntity);
            return depName + " Status set to: " + status;
        }
    }
    public Optional<List<DoctorEntity>> filterbyDepartment(String department)
    {
        return doctorManagement.filterByDepartment(department);
    }
    

}
