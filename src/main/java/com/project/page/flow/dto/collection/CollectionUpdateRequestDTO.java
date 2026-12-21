package com.project.page.flow.dto.collection;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CollectionUpdateRequestDTO {

    @NotBlank(message = "Collection name cannot be empty")
    @Size( max = 100, message = "Collection name should be under 100 characters")
    private String name;

    @NotEmpty(message = "Collection description cannot be empty")
    private String description;
}
