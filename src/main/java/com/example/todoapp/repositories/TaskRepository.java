package com.example.todoapp.repositories;

import com.example.todoapp.models.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    public List<Task> findByDone(Boolean done);
}
