package com.project.page.flow.mapper;

import com.project.page.flow.dto.resource.ResourceResponseDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.entity.Resource;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    Resource toEntity(ResourceSaveRequestDTO dto);

    ResourceResponseDTO toResponseDTO(Resource resource);

    List<ResourceResponseDTO> toResponseDTOList(List<Resource> resources);
}
