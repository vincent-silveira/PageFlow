package com.project.page.flow.repository;

import com.project.page.flow.entity.Collection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CollectionRepository {

    @PersistenceContext
    private EntityManager collectionEntityManager;

    public void saveCollection(Collection collection){
        collectionEntityManager.persist(collection);
    }

    public void deleteCollection(Collection collection){
        collectionEntityManager.remove(collection);
    }

    public Collection findCollectionById(Long id, Long userId){
        return collectionEntityManager.createQuery(
                "SELECT c FROM Collection c WHERE c.id = :id AND c.user.id = :userId",
                        Collection.class)
                .setParameter("id", id)
                .setParameter("userId", userId)
                .getSingleResultOrNull();
    }

    public List<Collection> findAllCollections(Long userId){
        return collectionEntityManager.createQuery(
                "SELECT c FROM Collection c WHERE c.user.id = :userId",
                        Collection.class)
                .setParameter("userId", userId)
                .getResultList();
    }

}
