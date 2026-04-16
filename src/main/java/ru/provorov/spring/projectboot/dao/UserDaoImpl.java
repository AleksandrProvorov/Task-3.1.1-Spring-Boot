package ru.provorov.spring.projectboot.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.provorov.spring.projectboot.model.User;

import java.util.List;


@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<User> getAllUsers() {
        List<User> allUsers = entityManager.createQuery("from User", User.class).getResultList();
        return allUsers;
    }

    @Override
    public User getUserById(Long id) {
        User byId = entityManager.find(User.class, id);
        return byId;
    }

    @Override
    public void saveOrUpdate(User user) {
        if (user.getId() == null) {
            entityManager.persist(user);
        } else if (user.getId() != null) {
            entityManager.merge(user);
        }
    }

    @Override
    public void delete(Long id) {
        User user = entityManager.find(User.class, id);
        if (user != null) {
            entityManager.remove(user);
        }
    }
}