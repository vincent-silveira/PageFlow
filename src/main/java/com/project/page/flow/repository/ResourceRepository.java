package com.project.page.flow.repository;

import com.project.page.flow.entity.Resource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceRepository {

    @PersistenceContext
    private EntityManager resourceEntityManager;

    public void saveResource(Resource resource){
        resourceEntityManager.persist(resource);
    }

    public void deleteResource(Resource resource){
        resourceEntityManager.remove(resource);
    }

    public Resource findResourceById(Long id, Long collectionId, Long userId){
        return resourceEntityManager.createQuery(
                "SELECT r FROM Resource r WHERE r.id = :id AND r.collection.id = :collectionId AND r.collection.user.id = :userId",
                Resource.class )
                .setParameter("id", id)
                .setParameter("collectionId", collectionId)
                .setParameter("userId", userId)
                .getSingleResultOrNull();
    }

    public List<Resource> findAllResources(Long collectionId,
                                           Long userId,
                                           int page,
                                           int size,
                                           String sortBy,
                                           String direction){



        String query = "SELECT r FROM Resource r " +
                "WHERE r.collection.id = :collectionId " +
                "AND r.collection.user.id = :userId " +
                "ORDER BY r." + sortBy + " " + direction.toUpperCase() +
                ", r.id ASC";



        return resourceEntityManager.createQuery(
                query,
                Resource.class)
                .setParameter("collectionId",collectionId)
                .setParameter("userId", userId)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    public Long countAllResources(Long collectionId, Long userId){
        return resourceEntityManager.createQuery(
                "SELECT count(r) FROM Resource r WHERE r.collection.id = :collectionId AND r.collection.user.id = :userId ",
                Long.class)
                .setParameter("collectionId", collectionId)
                .setParameter("userId", userId)
                .getSingleResult();
    }
}
