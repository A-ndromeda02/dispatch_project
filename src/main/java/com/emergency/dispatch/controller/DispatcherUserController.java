package com.emergency.dispatch.controller;

import com.emergency.dispatch.model.DispatcherUser;
import com.emergency.dispatch.service.DispatcherUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class DispatcherUserController {

    private final DispatcherUserService userService;

    public DispatcherUserController(DispatcherUserService userService) {
        this.userService = userService;
    }

    // List all users
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "list-users"; // JSP page
    }

    // Show create form
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new DispatcherUser());
        return "create-user"; // JSP page
    }

    // Handle form submit
    @PostMapping("/create")
    public String createUser(@ModelAttribute DispatcherUser user) {
        userService.save(user);
        return "redirect:/users";
    }

    // Show update form
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        DispatcherUser user = userService.findById(id);
        model.addAttribute("user", user);
        return "update-user";
    }

    // Handle update
    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute DispatcherUser updatedUser) {
        userService.update(id, updatedUser);
        return "redirect:/users";
    }
}
