package ru.kata.dao;

import ru.kata.entity.User;

import java.util.List;

public interface UserDao {

    // Получить всех пользователей
    List<User> getAllUsers();

    // Сохранить нового пользователя
    void saveUser(User user);

    // Обновить пользователя по полученному id и параметрам
    void updateUser(int id, String firstName, String lastName, int age);

    // Удалить пользователя по полученному id
    void deleteUser(int id);

}

