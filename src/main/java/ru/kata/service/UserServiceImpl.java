package ru.kata.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.dao.UserDaoImpl;
import ru.kata.entity.User;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService{

    private final UserDaoImpl userDao;

    @Autowired
    public UserServiceImpl(UserDaoImpl userDao) {
        this.userDao = userDao;
    }

    // Получает список всех пользователей из DAO-слоя.
    @Transactional(readOnly = true)
    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    // Создает нового пользователя и передает его в DAO для сохранения в базе данных.
    @Override
    public void saveUser(String firstName, String lastName, int age) {
        userDao.saveUser(new User(firstName, lastName, age));
    }

    // Обновляет существующего пользователя, передавая данные в DAO.
    @Override
    public void updateUser(int id, String firstName, String lastName, int age) {
        userDao.updateUser(id, firstName, lastName, age);
    }

    // Удаляет пользователя по его ID, используя DAO.
    @Override
    public void deleteUser(int id) {
        userDao.deleteUser(id);
    }
}
