package ru.provorov.spring.projectboot.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.provorov.spring.projectboot.model.User;
import ru.provorov.spring.projectboot.service.UserService;


@Controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }


    @GetMapping("/users/create")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new User());
        return "create-user";
    }


    @PostMapping("/users/create")
    public String createUser(@Valid User user, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "create-user";
        }
        userService.saveOrUpdate(user);
        return "redirect:/users";
    }


    @GetMapping("/users/update")
    public String showUpdateForm(@RequestParam Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "update-user";
    }


    @PostMapping("/users/update")
    public String updateUser(@Valid User user, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "update-user";
        }
        userService.saveOrUpdate(user);
        return "redirect:/users";
    }


    @PostMapping("/users/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.delete(id);
        return "redirect:/users";
    }
}
