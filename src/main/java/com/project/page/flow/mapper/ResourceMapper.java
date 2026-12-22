package com.project.page.flow.mapper;

import com.project.page.flow.dto.resource.ResourceResponseDTO;
import com.project.page.flow.dto.resource.ResourceResponsePageDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.entity.Resource;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ResourceMapper {

    Resource toEntity(ResourceSaveRequestDTO dto);

    ResourceResponseDTO toResponseDTO(Resource resource);

    ResourceResponsePageDTO toPageResponseDTO(Page<Resource> resources);
}
