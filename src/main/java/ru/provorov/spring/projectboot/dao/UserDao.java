package ru.provorov.spring.projectboot.dao;

import ru.provorov.spring.projectboot.model.User;

import java.util.List;

public interface UserDao {
    List<User> getAllUsers();

    User getUserById(Long id);

    void saveOrUpdate(User user);

    void delete(Long id);
}
