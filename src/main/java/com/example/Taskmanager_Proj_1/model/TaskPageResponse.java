package com.example.Taskmanager_Proj_1.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class TaskPageResponse {
    private List<TaskDTO> tasks;
    private int currentPage;
    private int totalPages;
    private long totalElements;
    private int pageSize;
    private boolean hasNext;
    private boolean hasPrevious;

    public TaskPageResponse(Page<Task> taskPage) {
        this.tasks = taskPage.getContent().stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
        this.currentPage = taskPage.getNumber();
        this.totalPages = taskPage.getTotalPages();
        this.totalElements = taskPage.getTotalElements();
        this.pageSize = taskPage.getSize();
        this.hasNext = taskPage.hasNext();
        this.hasPrevious = taskPage.hasPrevious();
    }
}

