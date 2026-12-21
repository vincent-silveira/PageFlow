package com.project.page.flow.dto.resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceResponsePageDTO {

    private List<ResourceResponseDTO> content;

    private long totalElements;

    private int pageNumber;

    private int pageSize;

    private long totalPages;

    private boolean first;

    private boolean last;
}
