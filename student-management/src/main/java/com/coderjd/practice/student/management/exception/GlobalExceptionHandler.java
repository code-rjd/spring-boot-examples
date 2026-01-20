package com.coderjd.practice.student.management.exception;

import com.coderjd.practice.student.management.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = StudentNotFoundException.class)
    public ResponseEntity<Object> handleStudentNotFoundException(StudentNotFoundException ex){
        return new  ResponseEntity<>("Student not found.",HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
