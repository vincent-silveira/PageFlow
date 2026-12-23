package com.project.page.flow.controller;

import com.project.page.flow.dto.auth.LoginRequestDTO;
import com.project.page.flow.dto.auth.LoginResponseDTO;
import com.project.page.flow.dto.auth.RegisterRequestDTO;
import com.project.page.flow.dto.auth.RegisterResponseDTO;
import com.project.page.flow.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/register")
    public RegisterResponseDTO register(@RequestBody @Valid RegisterRequestDTO dto){
        return authService.registerUser(dto);


    }

    @PostMapping(value = "/login")
    public LoginResponseDTO login(@RequestBody @Valid LoginRequestDTO dto){
        return authService.loginUser(dto);
    }
}
