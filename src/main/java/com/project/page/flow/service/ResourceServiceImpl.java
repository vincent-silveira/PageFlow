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
                             Long collectionId, Long userId) {
        Collection collection = collectionRepository
                .findCollectionById(collectionId, userId);

        if(collection == null)
            throw new CollectionNotFoundException("Collection with id: " + collectionId + " not found");

        Resource resource = resourceMapper.toEntity(dto);
        resource.setCollection(collection);

        resourceRepository.saveResource(resource);
    }

    @Override
    @Transactional
    public void updateResource(Long id,
                               ResourceUpdateRequestDTO dto,
                               Long collectionId, Long userId) {

        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

        resource.setTitle(dto.getTitle());
        resource.setContent(dto.getContent());
        resource.setUrl(dto.getUrl());

    }

    @Override
    @Transactional
    public void deleteResource(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

        resourceRepository.deleteResource(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceResponseDTO findResourceById(Long id, Long collectionId, Long userId) {
        Resource resource = resourceRepository.findResourceById(id, collectionId, userId);

        if(resource == null){
            throw new ResourceNotFoundException("Resource with id: " + id + " not found");
        }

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

        if (page < 0) {
            throw new InvalidPaginationException("Page cannot be negative");
        }

        if (size <= 0) {
            throw new InvalidPaginationException("Page size must be greater than zero");
        }

        if(size > 100){
            throw new InvalidPaginationException("Page size cannot exceed 100");
        }

        if(!(sortBy.equals("title") || sortBy.equals("createdAt"))){
            throw new InvalidSortingException("Invalid sorting field: " + sortBy);
        }

        if(!(direction.equalsIgnoreCase("ASC") || direction.equalsIgnoreCase("DESC"))){
            throw new InvalidSortingException("Invalid sorting direction: " + direction);
        }

        String searchParameter = (search == null || search.trim().isBlank()) ? null : "%" + search.trim() + "%";

        Collection collection = collectionRepository
                .findCollectionById(collectionId, userId);

        if (collection == null) {
            throw new CollectionNotFoundException(
                    "Collection with id: " + collectionId + " not found"
            );
        }


        List<Resource> resourceList = resourceRepository.findAllResources(collectionId, userId, page, size, sortBy, direction, searchParameter);
        long totalResources = resourceRepository.countAllResources(collectionId, userId, searchParameter);

        long totalPages =  totalResources / size + (totalResources % size == 0 ? 0 : 1);

        ResourceResponsePageDTO responsePageDTO = new ResourceResponsePageDTO();
        responsePageDTO.setContent(resourceMapper.toResponseDTOList(resourceList));
        responsePageDTO.setTotalElements(totalResources);
        responsePageDTO.setPageNumber(page);
        responsePageDTO.setPageSize(size);
        responsePageDTO.setTotalPages(totalPages);
        responsePageDTO.setFirst(page == 0);
        responsePageDTO.setLast(page >= totalPages-1);

        return responsePageDTO;
    }
}
