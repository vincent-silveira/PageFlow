package com.project.page.flow.service;

import com.project.page.flow.dto.collection.CollectionFetchResponseDTO;
import com.project.page.flow.dto.collection.CollectionSaveRequestDTO;
import com.project.page.flow.dto.collection.CollectionUpdateRequestDTO;
import com.project.page.flow.exception.custom.CollectionNotFoundException;
import com.project.page.flow.exception.custom.UserNotFoundException;
import com.project.page.flow.entity.Collection;
import com.project.page.flow.entity.User;
import com.project.page.flow.mapper.CollectionMapper;
import com.project.page.flow.repository.CollectionRepository;
import com.project.page.flow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CollectionServiceImpl implements CollectionService{

    private final CollectionRepository collectionRepository;
    private final UserRepository userRepository;
    private final CollectionMapper collectionMapper;

    public CollectionServiceImpl(
            CollectionRepository collectionRepository,
            UserRepository userRepository,
            CollectionMapper collectionMapper){
        this.collectionRepository = collectionRepository;
        this.userRepository = userRepository;
        this.collectionMapper = collectionMapper;
    }

    @Override
    @Transactional
    public void saveCollection(CollectionSaveRequestDTO dto, Long userId) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() -> new UserNotFoundException
                        ("User with id: " + userId + " not found"));


        Collection collection = collectionMapper.toSaveEntity(dto);
        collection.setUser(user);

        collectionRepository.save(collection);
    }

    @Override
    @Transactional
    public void updateCollection(Long id, CollectionUpdateRequestDTO dto, Long userId) {
        Collection collection = collectionRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + id + " not found"));

        collection.setName(dto.getName());
        collection.setDescription(dto.getDescription());

    }

    @Override
    @Transactional
    public void deleteCollection(Long id, Long userId) {

        Collection collection = collectionRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + id + " not found"));

        collectionRepository.delete(collection);
    }

    @Override
    @Transactional(readOnly = true)
    public CollectionFetchResponseDTO findCollectionById(Long id, Long userId) {
        Collection collection = collectionRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow( () -> new CollectionNotFoundException
                        ("Collection with id: " + id + " not found"));

        return collectionMapper.toResponseDTO(collection);
    }

    @Override
    @Transactional( readOnly = true )
    public List<CollectionFetchResponseDTO> findAllCollections(Long userId) {

        userRepository
                .findById(userId)
                .orElseThrow(() -> new UserNotFoundException
                        ("User with id: " + userId + " not found"));;

        List<Collection> collections = collectionRepository
                .findAllByUserId(userId);

        return collectionMapper.toResponseDTOList(collections);
    }
}
