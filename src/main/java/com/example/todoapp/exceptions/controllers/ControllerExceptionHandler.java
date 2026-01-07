package com.example.todoapp.exceptions.controllers;

import com.example.todoapp.exceptions.models.CustomError;
import com.example.todoapp.exceptions.customs.DatabaseException;
import com.example.todoapp.exceptions.customs.ResourceNotFoundException;
import com.example.todoapp.utils.validations.models.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class ControllerExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<CustomError> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;

        CustomError err = buildError(
                status,
                "Resource Not Found",
                e,
                request
        );

        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<CustomError> database(DatabaseException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;

        CustomError err = buildError(
                status,
                "Integrity Violation",
                e,
                request
        );

        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> methodArgumentNotValid(MethodArgumentNotValidException e, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ValidationError err = new ValidationError(
                Instant.now(),
                status.value(),
                "Validation Error",
                request.getRequestURI()
        );


        for (FieldError f : e.getBindingResult().getFieldErrors()){
            err.addError(f.getField(), f.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(err);
    }

    private CustomError buildError(
            HttpStatus status,
            String error,
            Exception e,
            HttpServletRequest request
    ) {
        return new CustomError(
                Instant.now(),
                status.value(),
                error,
                request.getRequestURI()
        );
    }
}
