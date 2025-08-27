package com.example.Taskmanager_Proj_1.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "taskid")
    private int taskId;

    @Column(name ="title")
    private String title;

    @Column(name ="description")
    private String description;

    @Column(name ="created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name ="status")
    @Enumerated(EnumType.STRING)
    private Status status = Status.Pending;
}


