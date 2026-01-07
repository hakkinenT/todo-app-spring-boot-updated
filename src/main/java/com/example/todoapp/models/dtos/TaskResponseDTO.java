package com.example.todoapp.models.dtos;

import com.example.todoapp.models.entities.Task;

import java.time.Instant;

public record TaskResponseDTO(
        Long id,
        String description,
        Boolean done,
        Instant createdAt
) {
    public TaskResponseDTO(Task entity){
        this(
                entity.getId(),
                entity.getDescription(),
                entity.getDone(),
                entity.getCreatedAt());
    }
}
