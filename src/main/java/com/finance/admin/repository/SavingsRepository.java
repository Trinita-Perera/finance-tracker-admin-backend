package com.finance.admin.repository;

import com.finance.admin.model.Savings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavingsRepository extends JpaRepository<Savings, Integer> {
    List<Savings> findByUserId(Integer userId);
    List<Savings> findByGoalNameContainingIgnoreCase(String goalName);
    List<Savings> findByUserIdAndGoalNameContainingIgnoreCase(Integer userId, String goalName);
}

