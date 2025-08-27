package com.example.Taskmanager_Proj_1.services;

import com.example.Taskmanager_Proj_1.exceptions.ErrorResponse;
import com.example.Taskmanager_Proj_1.model.Task;
import com.example.Taskmanager_Proj_1.model.TaskDTO;
import com.example.Taskmanager_Proj_1.repository.TaskRepository;
import com.example.Taskmanager_Proj_1.validators.TaskValidator;
import com.example.Taskmanager_Proj_1.ProfantiyFilter.ProfanityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class createTaskService {
	public TaskRepository taskRepository;
	private final ProfanityService profanityService;

	public createTaskService(TaskRepository taskRepository, ProfanityService profanityService){
		this.taskRepository = taskRepository;
		this.profanityService = profanityService;
	}

	public ResponseEntity<?> execute(Task task){
		try {
			TaskValidator.execute(task);
		} catch (IllegalArgumentException e){
			ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}

		if (task.getDescription() != null && !task.getDescription().isBlank()) {
			var resp = profanityService.checkText(task.getDescription());
			task.setDescription(resp.getCensoredText());
		}

		Task savedTask = taskRepository.save(task);
		TaskDTO taskDTO = new TaskDTO(savedTask);
		return ResponseEntity.status(HttpStatus.CREATED).body(taskDTO);
	}
}

