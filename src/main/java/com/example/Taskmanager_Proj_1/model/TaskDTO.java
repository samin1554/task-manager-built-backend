package com.example.Taskmanager_Proj_1.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TaskDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @Size(max = 1000, message = "Description must be less than 1000 characters")
    private String description;

    @NotNull(message = "Status is required")
    private String status;


    public TaskDTO(Task task) {
        this.id = (long) task.getTaskId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.status = task.getStatus().name(); // Assuming status is an enum
    }
}
