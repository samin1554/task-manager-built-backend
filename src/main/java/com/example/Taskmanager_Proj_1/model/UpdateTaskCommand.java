package com.example.Taskmanager_Proj_1.model;

import lombok.Getter;

@Getter
public class UpdateTaskCommand {
    private Integer taskId;
    private Task task;
    public UpdateTaskCommand(Integer taskId, Task task){
        this.taskId = taskId;
        this.task = task;
    }
}
