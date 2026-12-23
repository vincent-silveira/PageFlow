package com.project.page.flow.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {
    @NotBlank(message = "Email cannot be empty")
    @Email( message = "Enter a valid email address")
    @Size(max = 150,
            message = "Email must not exceed 150 characters")
    private String email;

    @NotBlank (message = "Password cannot be empty")
    @Size(min = 8,
            message = "Password must contain at-least 8 characters")
    private String password;
}
