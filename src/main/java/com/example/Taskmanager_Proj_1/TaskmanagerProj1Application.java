package com.example.Taskmanager_Proj_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TaskmanagerProj1Application {

	public static void main(String[] args) {
		SpringApplication.run(TaskmanagerProj1Application.class, args);
	}

}
