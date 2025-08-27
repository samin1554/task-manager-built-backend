package com.example.Taskmanager_Proj_1.validators;

import com.example.Taskmanager_Proj_1.model.Status;
import com.example.Taskmanager_Proj_1.model.Task;
import org.springframework.util.StringUtils;

import java.util.Set;

public class TaskValidator {

    private TaskValidator() {
        // Private constructor to prevent instantiation
    }

    public static void execute(Task task) {
        // Title validation
        if (StringUtils.isEmpty(task.getTitle())) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }

        if (task.getTitle().length() > 255) {
            throw new IllegalArgumentException("Title must be less than 255 characters");
        }

        // Description validation
        if (StringUtils.isEmpty(task.getDescription())) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }

        if (task.getDescription().length() < 10) {
            throw new IllegalArgumentException("Description must be at least 10 characters long");
        }

        if (task.getDescription().length() > 1000) {
            throw new IllegalArgumentException("Description must be less than 1000 characters");
        }

        // Status validation
        if (task.getStatus() == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        Set<Status> validStatuses = Set.of(Status.Pending, Status.In_Progress, Status.Completed, Status.Canceled);
        if (!validStatuses.contains(task.getStatus())) {
            throw new IllegalArgumentException("Invalid status value");
        }

        // Add validation for status values if needed
        // For example, check if status is one of: TODO, IN_PROGRESS, DONE
    }
}

