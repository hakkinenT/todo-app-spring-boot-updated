package com.example.todoapp.models.dtos;

import jakarta.validation.constraints.Size;

public record TaskUpdateDTO(
        @Size(min = 3, max = 255, message = "Description must have between 3 and 255 characters")
        String description,
        Boolean done
) {
}
