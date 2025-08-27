package com.example.Taskmanager_Proj_1.security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class CreateNewUserController {
    private final PasswordEncoder passwordEncoder;
    private final CustomUserRepository customUserRepository;

    public CreateNewUserController(PasswordEncoder passwordEncoder, CustomUserRepository customUserRepository){
        this.passwordEncoder = passwordEncoder;
        this.customUserRepository = customUserRepository;
    }

    @PostMapping("/Createuser")
    public ResponseEntity<String> createUser(@RequestBody CustomUser customUser){
        Optional<CustomUser> optionalUser = customUserRepository.findById(customUser.getUsername());
        if(optionalUser.isEmpty()){
            CustomUser newUser = new CustomUser(
                customUser.getUsername(), 
                passwordEncoder.encode(customUser.getPassword()),
                customUser.getRoles() != null ? customUser.getRoles() : Role.USER
            );
            customUserRepository.save(newUser);
            return ResponseEntity.ok("User created successfully");
        }
        return ResponseEntity.badRequest().body("User already exists");
    }
}
