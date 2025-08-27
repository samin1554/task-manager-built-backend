package com.example.Taskmanager_Proj_1.controllers;

import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.model.TaskDTO;
import com.example.Taskmanager_Proj_1.model.UpdateTaskCommand;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import com.example.Taskmanager_Proj_1.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
@RequestMapping("/tasks") // Add class-level mapping
public class TaskController {

    private final createTaskService createTaskService;
    private final updateTaskServices updateTaskServices;
    private final deleteTaskService deleteTaskService;
    private final readTaskService readTaskService;
    private final getAllTasksService getAllTasksService;

    public TaskController(createTaskService createTaskService, updateTaskServices updateTaskServices, deleteTaskService deleteTaskService, readTaskService readTaskService, getAllTasksService getAllTasksService) {
        this.createTaskService = createTaskService;
        this.updateTaskServices = updateTaskServices;
        this.deleteTaskService = deleteTaskService;
        this.readTaskService = readTaskService;
        this.getAllTasksService = getAllTasksService;
    }


    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public ResponseEntity<?> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "taskId") String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return getAllTasksService.execute(pageable);
    }
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task){
        return createTaskService.execute(task);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<?> updateTask(@PathVariable int taskId, @RequestBody Task task){
        UpdateTaskCommand command = new UpdateTaskCommand(taskId, task);
        return updateTaskServices.execute(command);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable int taskId){

        return deleteTaskService.execute(taskId);
    }


    @GetMapping("/title/{title}") // Put specific paths before generic ones
    public Task getTaskByTitle(@PathVariable String title) {
        return taskRepository.findByTitle(title);
    }

    @GetMapping("/{taskId}")
    @Cacheable("TaskCache")
    public ResponseEntity<?> getTaskById(@PathVariable int taskId) {
        return readTaskService.execute(taskId);
    }





}


