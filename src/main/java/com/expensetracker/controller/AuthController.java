package com.expensetracker.controller;

import com.expensetracker.dto.AuthDTO;
import com.expensetracker.dto.JwtResponseDTO;
import com.expensetracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<JwtResponseDTO> register(@Valid @RequestBody AuthDTO authDTO) {
        JwtResponseDTO response = userService.register(authDTO);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<JwtResponseDTO> login(@Valid @RequestBody AuthDTO authDTO) {
        JwtResponseDTO response = userService.login(authDTO);
        return ResponseEntity.ok(response);
    }
}
