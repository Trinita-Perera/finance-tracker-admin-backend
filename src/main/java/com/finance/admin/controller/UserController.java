package com.finance.admin.controller;

import com.finance.admin.model.User;
import com.finance.admin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/search")
    public List<User> searchUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {
        if (name != null && email != null) {
            return userService.searchUsersByNameAndEmail(name, email);
        } else if (name != null) {
            return userService.searchUsersByName(name);
        } else if (email != null) {
            return userService.searchUsersByEmail(email);
        }
        return userService.getAllUsers();
    }
}

