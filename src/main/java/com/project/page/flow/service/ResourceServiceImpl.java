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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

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
            Long userId,
            int page,
            int size,
            String sortBy,
            String direction,
            String search) {

        if (page < 0 || size <= 0) {
            throw new InvalidPaginationException(
                    "Page must be non-negative and size must be positive"
            );
        }

        Set<String> validSortFields = Set.of(
                "id",
                "title",
                "createdAt"
        );

        if (sortBy == null || !validSortFields.contains(sortBy)) {
            throw new InvalidSortingException(
                    "Invalid sorting field: " + sortBy
            );
        }

        if(!(direction.equalsIgnoreCase("ASC") ||
                direction.equalsIgnoreCase("DESC"))){
            throw new InvalidSortingException(
                    "Invalid sorting direction"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.fromString(direction), sortBy));


        collectionRepository
                .findByIdAndUserId(collectionId, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + collectionId + " not found"));


        System.out.println(search);
        Page<Resource> resources = (search == null || search.isBlank()) ?
                resourceRepository.
                findAllByCollection_IdAndCollection_User_Id(collectionId, userId, pageable)
                :
                resourceRepository.
                        findByCollection_IdAndCollection_User_IdAndTitleContainingIgnoreCase
                                (collectionId, userId, search.trim(), pageable);

        if (resources.getTotalElements() > 0 &&
                page >= resources.getTotalPages()) {

            throw new InvalidPaginationException(
                    "Requested page " + page
                            + " does not exist. Total pages available: "
                            + resources.getTotalPages()
            );
        }

        return  resourceMapper.toPageResponseDTO(resources);
    }
}
