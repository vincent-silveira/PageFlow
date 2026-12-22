package com.project.page.flow.repository;

import com.project.page.flow.entity.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {

    Optional<Resource> findByIdAndCollection_IdAndCollection_User_Id
            (Long id, Long collectionId, Long userId);

    Page<Resource> findAllByCollection_IdAndCollection_User_Id
            (Long collectionId, Long userId, Pageable pageable);


    Page<Resource> findByCollection_IdAndCollection_User_IdAndTitleContainingIgnoreCase(
            Long collectionId,
            Long userId,
            String title,
            Pageable pageable
    );
}
