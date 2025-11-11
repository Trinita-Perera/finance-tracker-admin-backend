package com.finance.admin.service;

import com.finance.admin.model.User;
import com.finance.admin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    public List<User> searchUsersByEmail(String email) {
        return userRepository.findByEmailContainingIgnoreCase(email);
    }

    public List<User> searchUsersByNameAndEmail(String name, String email) {
        return userRepository.findByNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
    }
}
