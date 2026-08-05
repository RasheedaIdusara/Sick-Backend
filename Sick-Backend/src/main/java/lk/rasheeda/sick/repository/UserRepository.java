package lk.rasheeda.sick.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.rasheeda.sick.entity.User;

public class UserRepository {

    @PersistenceContext
    private EntityManager em;

    public void save(User user){

        em.persist(user);

    }


}
