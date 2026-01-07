package com.example.todoapp.controllers;

import com.example.todoapp.models.dtos.TaskCreateDTO;
import com.example.todoapp.models.dtos.TaskResponseDTO;
import com.example.todoapp.models.dtos.TaskUpdateDTO;
import com.example.todoapp.services.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @Operation(summary = "List all Tasks")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of Tasks"),
    })
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(){
        List<TaskResponseDTO> response = taskService.getAllTasks();

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Find Task by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task founded"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable("id") Long id){
        TaskResponseDTO response = taskService.getTaskById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Create a new Task")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Task created"),
        @ApiResponse(responseCode = "400", description = "Validation error")
    })
    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskCreateDTO taskDTO){
        TaskResponseDTO response = taskService.insert(taskDTO);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @Operation(summary = "Update a Task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task updated"),
            @ApiResponse(responseCode = "400", description = "Validation error"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @PutMapping(value = "/{id}", consumes = "application/json", produces = "application/json")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable("id") Long id,
            @Valid @RequestBody TaskUpdateDTO taskDTO){
        TaskResponseDTO response = taskService.update(id,taskDTO);

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a Task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Task deleted"),
            @ApiResponse(responseCode = "400", description = "Integrity Violation"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable("id") Long id){
        taskService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
