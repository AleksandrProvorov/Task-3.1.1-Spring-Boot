package ru.provorov.spring.projectboot.service;

import ru.provorov.spring.projectboot.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();

    User getUserById(Long id);

    void saveOrUpdate(User user);

    void delete(Long id);
}
