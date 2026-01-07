package com.example.todoapp.exceptions.errors;

public record FieldViolation (
        String field,
        String message
){
}
