package com.example.Taskmanager_Proj_1.services;

import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.model.TaskDTO;
import com.example.Taskmanager_Proj_1.model.UpdateTaskCommand;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import com.example.Taskmanager_Proj_1.validators.TaskValidator;
import com.example.Taskmanager_Proj_1.ProfantiyFilter.ProfanityService;
import org.springframework.cache.annotation.CachePut;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class updateTaskServices {

    private final TaskRepository taskRepository;
    private final ProfanityService profanityService;

    public updateTaskServices(TaskRepository taskRepository, ProfanityService profanityService) {
        this.taskRepository = taskRepository;
        this.profanityService = profanityService;
    }

    @CachePut(value = "TaskCache", key = "#command.taskId")
    public ResponseEntity<TaskDTO> execute(UpdateTaskCommand command) {
        try {
            TaskValidator.execute(command.getTask());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Optional<Task> taskOptional = taskRepository.findById(command.getTaskId());
        if (taskOptional.isPresent()) {
            Task task = command.getTask();
            if (task.getDescription() != null && !task.getDescription().isBlank()) {
                var resp = profanityService.checkText(task.getDescription());
                task.setDescription(resp.getCensoredText());
            }
            task.setTaskId(command.getTaskId());
            Task savedTask = taskRepository.save(task);
            return ResponseEntity.ok(new TaskDTO(savedTask));
        }
        return ResponseEntity.notFound().build();
    }
}

