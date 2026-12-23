package com.example.hospitalManagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PatientNotFoundException.class)
    public String handlePatientNotFoundException(PatientNotFoundException patientNotFoundException)
    {
        return  patientNotFoundException.getMessage();
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> handleValidationException(
//            MethodArgumentNotValidException ex) {
//
//        Map<String, String> errors = new HashMap<>();
//
//        ex.getBindingResult().getFieldErrors().forEach(error ->
//                errors.put(error.getField(), error.getDefaultMessage())
//        );
//
//        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//    }
    public ArrayList<String> handleValidationException(MethodArgumentNotValidException methodArgumentNotValidException)
    {
        ArrayList<String> errorAl=new ArrayList<>();
        methodArgumentNotValidException.getBindingResult().getFieldErrors().forEach(fieldError ->errorAl.add( fieldError.getDefaultMessage()));
 return errorAl;
    }
}
