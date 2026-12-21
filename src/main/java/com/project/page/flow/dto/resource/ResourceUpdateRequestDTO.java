package com.project.page.flow.dto.resource;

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
public class ResourceUpdateRequestDTO {

    @NotBlank(message = "Title cannot be empty")
    @Size( min = 2, max = 100,
            message = "Title must contain between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Content cannot be empty")
    @Size(
            max = 10000,
            message = "Content cannot exceed 10000 characters"
    )
    private String content;

    @NotBlank(message = "URL cannot be empty")
    @Size(
            max = 2048,
            message = "URL cannot exceed 10000 characters"
    )
    @Pattern(
            regexp = "^(https?://).+",
            message = "URL must start with http:// or https://"
    )
    private String url;
}
