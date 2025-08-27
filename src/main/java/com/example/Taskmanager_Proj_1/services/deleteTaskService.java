package com.example.Taskmanager_Proj_1.services;

import com.example.Taskmanager_Proj_1.exceptions.ErrorResponse;
import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class deleteTaskService {

    private final TaskRepository taskRepository;

    public deleteTaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public ResponseEntity<?> execute (Integer taskId){
        if (taskId == null || taskId <= 0) {
            return ResponseEntity.badRequest().body(new ErrorResponse("Task ID must be a positive number"));
        }

        Optional<Task> taskOptional = taskRepository.findById(taskId);
        if (taskOptional.isPresent()) {
            taskRepository.deleteById(taskId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
