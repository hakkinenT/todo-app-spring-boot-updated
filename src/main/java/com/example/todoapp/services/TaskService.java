package com.example.todoapp.services;

import com.example.todoapp.exceptions.customs.DatabaseException;
import com.example.todoapp.exceptions.customs.ResourceNotFoundException;
import com.example.todoapp.models.dtos.TaskCreateDTO;
import com.example.todoapp.models.dtos.TaskResponseDTO;
import com.example.todoapp.models.dtos.TaskUpdateDTO;
import com.example.todoapp.models.entities.Task;
import com.example.todoapp.repositories.TaskRepository;

import com.example.todoapp.utils.mapper.TaskMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository taskRepository, TaskMapper mapper) {
        this.taskRepository = taskRepository;
        this.mapper = mapper;
    }


    @Transactional
    public TaskResponseDTO insert(TaskCreateDTO taskDTO){
        Task task = new Task();
        mapper.copyDTOToEntity(taskDTO, task);

        task = taskRepository.save(task);

        return new TaskResponseDTO(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks(){
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(TaskResponseDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task " + id + " not found"));
        return new TaskResponseDTO(task);
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> filterByDone(Boolean done){
        List<Task> tasks = taskRepository.findByDone(done);
        return tasks.stream().map(TaskResponseDTO::new).toList();
    }

    @Transactional
    public TaskResponseDTO update(Long id, TaskUpdateDTO taskDTO){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task " + id + " not found"));

        mapper.copyDTOToEntity(taskDTO, task);

        task = taskRepository.save(task);

        return new TaskResponseDTO(task);
    }

    @Transactional
    public void delete(Long id){
        if(!taskRepository.existsById(id)){
            throw new ResourceNotFoundException("Task " + id + " not found");
        }

        try {
            taskRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("Integrity violation");
        }
    }


}
