package com.example.todoapp.models.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateDTO(
        @NotBlank(message = "Description is required")
        @Size(min = 3, max = 255, message = "Description must have between 3 and 255 characters")
        String description
) {
}
