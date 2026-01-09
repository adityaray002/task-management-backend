package com.assignment.task_manager.Controllers;

import com.assignment.task_manager.Entities.LoginRequest;
import com.assignment.task_manager.JWTSecurity.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest request) {
        String token = jwtUtil.generateToken(request.getEmail());
        return Map.of("token", token);
    }
}
