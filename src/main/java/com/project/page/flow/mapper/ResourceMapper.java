package com.project.page.flow.mapper;

import com.project.page.flow.dto.resource.ResourceFetchResponseDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.entity.Resource;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    Resource toEntity(ResourceSaveRequestDTO dto);

    ResourceFetchResponseDTO toResponseDTO(Resource resource);

    List<ResourceFetchResponseDTO> toResponseDTOList(List<Resource> resources);
}
