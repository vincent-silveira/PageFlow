package com.project.page.flow.controller;

import com.project.page.flow.dto.resource.*;
import com.project.page.flow.exception.custom.InvalidPaginationException;
import com.project.page.flow.service.ResourceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/user/{userId}/collections/{collectionId}/resources")
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService){
        this.resourceService = resourceService;
    }

    @PostMapping
    public ResponseEntity<ResourceOperationResponseDTO> saveResource(
            @Valid @RequestBody ResourceSaveRequestDTO dto,
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        resourceService.saveResource(dto, collectionId, userId);

        ResourceOperationResponseDTO response = new ResourceOperationResponseDTO();
        response.setMessage("Resource saved successfully");
        response.setCollectionId(collectionId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ResourceOperationResponseDTO> updateResource(
            @Valid @RequestBody ResourceUpdateRequestDTO dto,
            @PathVariable Long id,
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        resourceService.updateResource(id, dto, collectionId, userId);

        ResourceOperationResponseDTO response = new ResourceOperationResponseDTO();
        response.setMessage("Resource updated successfully");
        response.setCollectionId(collectionId);
        response.setId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResourceOperationResponseDTO> deleteResource(
            @PathVariable Long id,
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        resourceService.deleteResource(id, collectionId, userId);

        ResourceOperationResponseDTO response = new ResourceOperationResponseDTO();
        response.setMessage("Resource deleted successfully");
        response.setCollectionId(collectionId);
        response.setId(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping( value = "/{id}")
    public ResponseEntity<ResourceResponseDTO> findResource(
            @PathVariable Long id,
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        ResourceResponseDTO response = resourceService.findResourceById(id, collectionId, userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping()
    public ResponseEntity<ResourceResponsePageDTO> findAllResources(
            @PathVariable Long collectionId,
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,

            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String search){



        ResourceResponsePageDTO response = resourceService
                .findAllResources(collectionId, userId,
                        page, size,
                        sortBy, direction,
                        search);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
