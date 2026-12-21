package com.project.page.flow.dto.collection;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CollectionOperationResponseDTO {
    private Long id;
    private Long userId;
    private String message;
}
