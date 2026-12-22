package com.project.page.flow.service;

import com.project.page.flow.dto.resource.ResourceResponsePageDTO;
import com.project.page.flow.exception.custom.CollectionNotFoundException;
import com.project.page.flow.exception.custom.InvalidPaginationException;
import com.project.page.flow.exception.custom.InvalidSortingException;
import com.project.page.flow.exception.custom.ResourceNotFoundException;
import com.project.page.flow.dto.resource.ResourceResponseDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.dto.resource.ResourceUpdateRequestDTO;
import com.project.page.flow.entity.Collection;
import com.project.page.flow.entity.Resource;
import com.project.page.flow.mapper.ResourceMapper;
import com.project.page.flow.repository.CollectionRepository;
import com.project.page.flow.repository.ResourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResourceServiceImpl implements ResourceService{

    private final ResourceRepository resourceRepository;
    private final CollectionRepository collectionRepository;
    private final ResourceMapper resourceMapper;

    public ResourceServiceImpl(ResourceRepository resourceRepository,
                               CollectionRepository collectionRepository,
                               ResourceMapper resourceMapper){
        this.resourceRepository = resourceRepository;
        this.collectionRepository = collectionRepository;
        this.resourceMapper = resourceMapper;
    }


    @Override
    @Transactional
    public void saveResource(ResourceSaveRequestDTO dto,
                             Long collectionId,
                             Long userId) {
        Collection collection = collectionRepository
                .findByIdAndUserId(collectionId, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + collectionId + " not found"));

        Resource resource = resourceMapper.toEntity(dto);
        resource.setCollection(collection);

        resourceRepository.save(resource);
    }

    @Override
    @Transactional
    public void updateResource(Long id,
                               ResourceUpdateRequestDTO dto,
                               Long collectionId,
                               Long userId) {

        Resource resource = resourceRepository
                .findByIdAndCollection_IdAndCollection_User_Id(id, collectionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Resource with id: " + id + " not found"));

        resource.setTitle(dto.getTitle());
        resource.setContent(dto.getContent());
        resource.setUrl(dto.getUrl());

    }

    @Override
    @Transactional
    public void deleteResource(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository
                .findByIdAndCollection_IdAndCollection_User_Id(id, collectionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Resource with id: " + id + " not found"));

        resourceRepository.delete(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceResponseDTO findResourceById(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository
                .findByIdAndCollection_IdAndCollection_User_Id(id, collectionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Resource with id: " + id + " not found"));

        return resourceMapper.toResponseDTO(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceResponsePageDTO findAllResources(
            Long collectionId,
            Long userId) {

        Collection collection = collectionRepository
                .findByIdAndUserId(collectionId, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + collectionId + " not found"));

        List<Resource> resources = resourceRepository.
                findAllResourcesByCollection_IdAndCollection_User_Id(collectionId, userId);

        ResourceResponsePageDTO responsePageDTO = new ResourceResponsePageDTO();
        responsePageDTO.setContent(resourceMapper.toResponseDTOList(resources));

        return responsePageDTO;
    }
}
