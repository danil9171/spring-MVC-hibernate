package ru.kata.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.entity.User;
import ru.kata.service.UserServiceImpl;

import java.util.List;

@Controller
public class CommonController {

    private final UserServiceImpl userService;

    @Autowired
    public CommonController(UserServiceImpl userService) {
        this.userService = userService;
    }

    // Перенаправляет запроса с корневого "/" на "/users-table"
    @RequestMapping("/")
    public String redirectToUsers(){
        return "redirect:/users-table";
    }

    // Получает список всех пользователей из сервиса, добавляет его в модель и возвращает имя представления "users-table" для отображения страницы с таблицей.
    @RequestMapping("/users-table")
    public String getUsersTablePage(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "users-table";
    }

    // Получает параметры для создания нового пользователя, передаёт их в сервис и перенаправляет запрос обратно на "/users-table".
    @RequestMapping(value = "/add-user", method = RequestMethod.POST)
    public String addUser(@RequestParam(name = "first-name") String firstName,
                          @RequestParam(name = "last-name") String lastName,
                          @RequestParam int age) {

        userService.saveUser(firstName, lastName, age);
        return "redirect:/users-table";
    }

    // Получает id пользователя для удаления, передаёт их в сервис и перенаправляет запрос обратно на "/users-table".
    @RequestMapping(value = "/delete-user", method = RequestMethod.POST)
    public String deleteUser(@RequestParam int id) {
        userService.deleteUser(id);
        return "redirect:/users-table";
    }

    // Получает параметры для редактирования существующего пользователя, передаёт их в сервис и перенаправляет запрос обратно на "/users-table."
    @RequestMapping(value = "/edit-user", method = RequestMethod.POST)
    public String editUser(@RequestParam int id,
                           @RequestParam(name = "first-name") String firstName,
                           @RequestParam(name = "last-name") String lastName,
                           @RequestParam int age) {

        userService.updateUser(id, firstName, lastName, age);
        return "redirect:/users-table";
    }

}
