package com.project.page.flow.dto.resource;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceFetchResponseDTO {

    private Long id;

    private String title;

    private String content;

    private String url;

}
