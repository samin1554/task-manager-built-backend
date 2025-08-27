package com.example.Taskmanager_Proj_1.layers;


import org.springframework.http.ResponseEntity;

public interface Query <I, O>{
    ResponseEntity<O> execute(I input);
}
