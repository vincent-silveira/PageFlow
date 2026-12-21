package com.project.page.flow.controller;

import com.project.page.flow.dto.resource.ResourceFetchResponseDTO;
import com.project.page.flow.dto.resource.ResourceOperationResponseDTO;
import com.project.page.flow.dto.resource.ResourceSaveRequestDTO;
import com.project.page.flow.dto.resource.ResourceUpdateRequestDTO;
import com.project.page.flow.service.ResourceService;
import jakarta.validation.Valid;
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
    public ResponseEntity<ResourceFetchResponseDTO> findResource(
            @PathVariable Long id,
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        ResourceFetchResponseDTO response = resourceService.findResourceById(id, collectionId, userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ResourceFetchResponseDTO>> findAllResources(
            @PathVariable Long collectionId,
            @PathVariable Long userId){

        List<ResourceFetchResponseDTO> response = resourceService.findAllResources(collectionId, userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
