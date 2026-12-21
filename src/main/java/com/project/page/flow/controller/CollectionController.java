package com.project.page.flow.controller;

import com.project.page.flow.dto.collection.CollectionFetchResponseDTO;
import com.project.page.flow.dto.collection.CollectionOperationResponseDTO;
import com.project.page.flow.dto.collection.CollectionSaveRequestDTO;
import com.project.page.flow.dto.collection.CollectionUpdateRequestDTO;
import com.project.page.flow.service.CollectionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/user/{userId}/collections")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService){
        this.collectionService = collectionService;
    }

    @PostMapping
    public ResponseEntity<CollectionOperationResponseDTO> saveCollection(
            @Valid @RequestBody CollectionSaveRequestDTO dto,
            @PathVariable Long userId
            ){
        collectionService.saveCollection(dto, userId);

        CollectionOperationResponseDTO response = new CollectionOperationResponseDTO();
        response.setMessage("Collection saved successfully");
        response.setUserId(userId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<CollectionOperationResponseDTO> updateCollection(
            @Valid @RequestBody CollectionUpdateRequestDTO dto,
            @PathVariable Long id,
            @PathVariable Long userId
    ){
        collectionService.updateCollection(id, dto, userId);

        CollectionOperationResponseDTO response = new CollectionOperationResponseDTO();
        response.setMessage("Collection updated successfully");
        response.setId(id);
        response.setUserId(userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<CollectionOperationResponseDTO> deleteCollection(
            @PathVariable Long id,
            @PathVariable Long userId
    ){
        collectionService.deleteCollection(id, userId);

        CollectionOperationResponseDTO response = new CollectionOperationResponseDTO();
        response.setMessage("Collection deleted successfully");
        response.setId(id);
        response.setUserId(userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CollectionFetchResponseDTO> findCollection(
            @PathVariable Long id,
            @PathVariable Long userId
    ){
        CollectionFetchResponseDTO response= collectionService.findCollectionById(id, userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping
    public ResponseEntity<List<CollectionFetchResponseDTO>> findAllCollections(
            @PathVariable Long userId
    ){
        List<CollectionFetchResponseDTO> response= collectionService.findAllCollections(userId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
