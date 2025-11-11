package com.finance.admin.service;

import com.finance.admin.model.Savings;
import com.finance.admin.repository.SavingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SavingsService {
    @Autowired
    private SavingsRepository savingsRepository;

    public List<Savings> getAllSavings() {
        return savingsRepository.findAll();
    }

    public List<Savings> searchSavingsByUserId(Integer userId) {
        return savingsRepository.findByUserId(userId);
    }

    public List<Savings> searchSavingsByGoalName(String goalName) {
        return savingsRepository.findByGoalNameContainingIgnoreCase(goalName);
    }

    public List<Savings> searchSavingsByUserIdAndGoalName(Integer userId, String goalName) {
        return savingsRepository.findByUserIdAndGoalNameContainingIgnoreCase(userId, goalName);
    }
}
