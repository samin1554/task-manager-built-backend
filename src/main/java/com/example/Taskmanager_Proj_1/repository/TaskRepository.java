package com.example.Taskmanager_Proj_1.repository;

import com.example.Taskmanager_Proj_1.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {

    public Task findByTitle(String title);

    @Query("SELECT t FROM Task t WHERE t.taskId = ?1")
    public Task findById(int taskId);  // Keep your custom name with @Query
}
