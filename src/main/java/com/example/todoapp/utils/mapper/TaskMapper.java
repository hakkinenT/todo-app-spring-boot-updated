package com.example.todoapp.utils.mapper;

import com.example.todoapp.models.dtos.TaskCreateDTO;
import com.example.todoapp.models.dtos.TaskUpdateDTO;
import com.example.todoapp.models.entities.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public void copyDTOToEntity(TaskCreateDTO dto, Task entity){
        entity.setDescription(dto.description());
    }

    public void copyDTOToEntity(TaskUpdateDTO dto, Task entity){
        if (dto.description() != null){
            entity.setDescription(dto.description());
        }

        if(dto.done() != null){
            entity.setDone(dto.done());
        }
    }
}
