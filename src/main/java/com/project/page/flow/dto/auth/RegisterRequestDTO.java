package com.project.page.flow.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {

    @NotBlank( message = "Name cannot be empty")
    @Size(min = 2, max = 100,
            message = "Name must contain between 2 and 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z]+([ '-][a-zA-Z]+)*$",
            message = "Name can only contain letters, spaces, hyphens and apostrophes"
    )
    private String name;

    @NotBlank (message = "Email cannot be empty")
    @Email( message = "Enter a valid email address")
    @Size(max = 150,
            message = "Email must not exceed 150 characters")
    private String email;

    @NotBlank (message = "Password cannot be empty")
    @Size(min = 8,
            message = "Password must contain at-least 8 characters")
    private String password;
}
