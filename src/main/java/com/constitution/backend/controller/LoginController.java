package com.constitution.backend.controller;

import com.constitution.backend.model.User;
import com.constitution.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Home API
    @GetMapping("/")
    public String home() {
        return "Backend is running 🚀";
    }

    // 🔐 LOGIN API (DB based)
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> data) {

        String username = data.get("username");
        String password = data.get("password");

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (user.getPassword().equals(password)) {
                return Map.of(
                        "success", true,
                        "role", user.getRole(),
                        "message", "Login successful"
                );
            }
        }

        return Map.of(
                "success", false,
                "message", "Invalid credentials"
        );
    }
}