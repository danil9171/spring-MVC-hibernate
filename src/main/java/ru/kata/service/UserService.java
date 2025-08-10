package ru.kata.service;

import ru.kata.entity.User;

import java.util.List;

public interface UserService {

    // Получить всех пользователей
    List<User> getAllUsers();

    // Сохранить нового пользователя
    void saveUser(String firstName, String lastName, int age);

    // Обновить пользователя по полученному id и параметрам
    void updateUser(int id, String firstName, String lastName, int age);

    // Удалить пользователя по полученному id
    void deleteUser(int id);

}
