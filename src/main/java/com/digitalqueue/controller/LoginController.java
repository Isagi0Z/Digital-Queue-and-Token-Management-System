package com.digitalqueue.controller;

import com.digitalqueue.model.User;
import com.digitalqueue.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        User existingUser = userRepository.findByEmail(loginRequest.getEmail());
        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
        }

        if (existingUser.getRole().equalsIgnoreCase(loginRequest.getRole())) {
            return ResponseEntity.ok(existingUser); // return full user info
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid role selected");
        }
    }
}
