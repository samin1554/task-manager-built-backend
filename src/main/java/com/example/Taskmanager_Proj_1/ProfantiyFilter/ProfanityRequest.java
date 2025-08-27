package com.example.Taskmanager_Proj_1.ProfantiyFilter;

import lombok.Data;

@Data
public class ProfanityRequest {
    private String text;

    public ProfanityRequest(String text) {
        this.text = text;
    }
}
