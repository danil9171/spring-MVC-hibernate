package ru.kata.dao;

import org.springframework.stereotype.Repository;
import ru.kata.entity.User;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    // Получает список всех пользователей из БД.
    @Override
    public List<User> getAllUsers() {
        Query query = entityManager.createQuery("SELECT u FROM User u ORDER BY u.id ASC");
        List<User> users = query.getResultList();
        return users;
    }

    // Сохраняет пользователя в БД.
    @Override
    public void saveUser(User user) {
        entityManager.persist(user);
    }

    // Обновляет пользователя в БД.
    @Override
    public void updateUser(int id, String firstName, String lastName, int age) {
        Query query = entityManager.createQuery("UPDATE User SET firstName = :firstName, lastName = :lastName, age = :age WHERE id = :id");
        query.setParameter("firstName", firstName);
        query.setParameter("lastName", lastName);
        query.setParameter("age", age);
        query.setParameter("id", id);
        query.executeUpdate();
    }

    // Удаляет пользователя из БД.
    @Override
    public void deleteUser(int id) {
        Query query = entityManager.createQuery("DELETE FROM User WHERE id = :id");
        query.setParameter("id", id);
        query.executeUpdate();
    }
}
