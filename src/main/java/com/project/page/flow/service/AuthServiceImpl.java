package com.project.page.flow.service;

import com.project.page.flow.dto.auth.LoginRequestDTO;
import com.project.page.flow.dto.auth.LoginResponseDTO;
import com.project.page.flow.dto.auth.RegisterRequestDTO;
import com.project.page.flow.dto.auth.RegisterResponseDTO;
import com.project.page.flow.entity.User;
import com.project.page.flow.exception.custom.EmailAlreadyExistsException;
import com.project.page.flow.repository.UserRepository;
import com.project.page.flow.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder encoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public RegisterResponseDTO registerUser(RegisterRequestDTO userDTO) {
        if(userRepository
                .findByEmail(userDTO.getEmail())
                .isPresent()
        ) {
            throw new EmailAlreadyExistsException("User with this email already exists");
        }

        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(encoder.encode(userDTO.getPassword()));

        userRepository.save(user);

        UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                        user.getEmail(),
                        user.getPassword(),
                        java.util.Collections.emptyList()
                );

        String token = jwtService.generateToken(userDetails);

        return new RegisterResponseDTO(
                "Registration successful",
                token,
                "Bearer"
        );
    }

    @Override
    @Transactional
    public LoginResponseDTO loginUser(LoginRequestDTO dto) {

        Authentication authentication =  authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );
        String token = jwtService.generateToken(
                (UserDetails) authentication.getPrincipal()
        );

        return new LoginResponseDTO(
                "Login successful",
                token,
                "Bearer"
        );
    }
}
