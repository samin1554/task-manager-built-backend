package com.example.Taskmanager_Proj_1.ProfantiyFilter;

import lombok.Data;

@Data
public class ProfanityResponse {
    private boolean containsProfanity;
    private String censoredText;
}
