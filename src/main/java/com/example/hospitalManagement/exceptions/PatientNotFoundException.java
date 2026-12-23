package com.example.hospitalManagement.exceptions;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class PatientNotFoundException extends  RuntimeException {

    public PatientNotFoundException(String msg)
    {
        super(msg);
    }

}
