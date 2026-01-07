package com.example.todoapp.exceptions.errors;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorType {

    RESOURCE_NOT_FOUND(
            "https://com.example.todoapp/problems/resource-not-found",
            "Resource not found",
            HttpStatus.NOT_FOUND
    ),

    INTEGRITY_VIOLATION(
            "https://com.example.todoapp/problems/integrity-violation",
            "Integrity violation",
            HttpStatus.BAD_REQUEST
    ),

    INVALID_DATA(
            "https://com.example.todoapp/problems/invalid-data",
            "Invalid Data",
            HttpStatus.BAD_REQUEST
    );

    private final String uri;
    private final String title;
    private final HttpStatus status;

    ErrorType(String uri, String title, HttpStatus status) {
        this.uri = uri;
        this.title = title;
        this.status = status;
    }
}
