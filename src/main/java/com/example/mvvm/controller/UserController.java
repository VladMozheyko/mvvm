package com.example.mvvm.controller;

import com.example.mvvm.model.User;
import com.example.mvvm.viewmodel.UserViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/")
    public String index(Model model) {
        // Создаем модель пользователя
        User user = new User("John Doe", "john.doe@example.com");

        // Создаем ViewModel на основе данных модели
        UserViewModel viewModel = new UserViewModel(user);

        // Передаем ViewModel в представление
        model.addAttribute("user", viewModel);
        return "index"; // Название HTML-шаблона
    }
}