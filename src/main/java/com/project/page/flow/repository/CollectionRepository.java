package com.project.page.flow.repository;

import com.project.page.flow.entity.Collection;
import com.project.page.flow.exception.custom.CollectionNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CollectionRepository extends JpaRepository<Collection, Long> {

    Optional<Collection> findByIdAndUserId(Long id, Long userId);

    List<Collection> findAllByUserId(Long userId);

}
