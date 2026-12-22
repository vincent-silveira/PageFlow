package com.project.page.flow.service;

import com.project.page.flow.dto.resource.ResourceResponseDTO;
import com.project.page.flow.dto.resource.ResourceResponsePageDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.dto.resource.ResourceUpdateRequestDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ResourceService {

    void saveResource(ResourceSaveRequestDTO dto, Long collectionId, Long userId);

    void updateResource(Long id, ResourceUpdateRequestDTO dto, Long collectionId, Long userId);

    void deleteResource(Long id, Long collectionId, Long userId);

    ResourceResponseDTO findResourceById(Long id, Long collectionId, Long userId);

    ResourceResponsePageDTO findAllResources(
            Long collectionId, Long userId,
            int size, int page,
            String sortBy, String direction,
            String search);
}
