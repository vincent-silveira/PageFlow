package com.project.page.flow.repository;

import com.project.page.flow.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    @PersistenceContext
    private EntityManager userEntityManager;

    public void saveUser(User user){
        userEntityManager.persist(user);
    }

    public User findUser(Long id){
        return userEntityManager.find(User.class, id);
    }

    public boolean emailExists(String email){
        Long count = userEntityManager.createQuery(
                "SELECT COUNT(u) FROM User u WHERE u.email = :email",
                Long.class)
                .setParameter("email", email)
                .getSingleResult();

        return count > 0;
    }
}
