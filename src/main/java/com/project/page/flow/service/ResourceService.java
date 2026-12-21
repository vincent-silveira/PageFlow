package com.project.page.flow.service;

import com.project.page.flow.dto.resource.ResourceFetchResponseDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.dto.resource.ResourceUpdateRequestDTO;

import java.util.List;

public interface ResourceService {

    void saveResource(ResourceSaveRequestDTO dto, Long collectionId, Long userId);

    void updateResource(Long id, ResourceUpdateRequestDTO dto, Long collectionId, Long userId);

    void deleteResource(Long id, Long collectionId, Long userId);

    ResourceFetchResponseDTO findResourceById(Long id, Long collectionId, Long userId);

    List<ResourceFetchResponseDTO> findAllResources(Long collectionId, Long userId);
}
