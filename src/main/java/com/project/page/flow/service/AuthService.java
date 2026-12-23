package com.project.page.flow.service;

import com.project.page.flow.dto.auth.LoginRequestDTO;
import com.project.page.flow.dto.auth.LoginResponseDTO;
import com.project.page.flow.dto.auth.RegisterRequestDTO;
import com.project.page.flow.dto.auth.RegisterResponseDTO;
import org.springframework.security.core.Authentication;

public interface AuthService {
    RegisterResponseDTO registerUser(RegisterRequestDTO dto);

    LoginResponseDTO loginUser(LoginRequestDTO dto);
}
