package com.example.todoapp.utils.validations.models;

import com.example.todoapp.exceptions.errors.CustomError;
import com.example.todoapp.utils.validations.dtos.FieldErrorDTO;
import lombok.Getter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
public class ValidationError extends CustomError {
    private final List<FieldErrorDTO> errors = new ArrayList<>();

    public ValidationError(Instant timestamp, Integer status, String error, String path) {
        super(timestamp, status, error, path);
    }

    public void addError(String field, String message) {
        this.errors.add(new FieldErrorDTO(field, message));
    }
}
