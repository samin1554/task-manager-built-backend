package com.example.Taskmanager_Proj_1.services;

import com.example.Taskmanager_Proj_1.exceptions.ErrorResponse;
import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;



@Service
public class readTaskService {
    private final TaskRepository taskRepository;

    public readTaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public ResponseEntity<?> execute(int taskId) {
        Task task = taskRepository.findById(taskId);  // Matches your repository return type
        if (task != null) {
            return ResponseEntity.ok(task);
        } else {
            ErrorResponse errorResponse = new ErrorResponse("Task not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
}



