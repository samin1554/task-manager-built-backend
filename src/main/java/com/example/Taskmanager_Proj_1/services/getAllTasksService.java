package com.example.Taskmanager_Proj_1.services;

import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.model.TaskPageResponse;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import org.springframework.data.domain.Page;        // Correct Spring Data Page
import org.springframework.data.domain.Pageable;   // Correct Spring Data Pageable
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class getAllTasksService {
    private final TaskRepository taskRepository;

    public getAllTasksService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public ResponseEntity<?> execute(Pageable pageable) {
        Page<Task> taskPage = taskRepository.findAll(pageable);
        TaskPageResponse response = new TaskPageResponse(taskPage);
        return ResponseEntity.ok(response);
    }
}
