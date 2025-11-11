package com.finance.admin.repository;

import com.finance.admin.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByNameContainingIgnoreCase(String name);
    List<User> findByEmailContainingIgnoreCase(String email);
    List<User> findByNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);
}

