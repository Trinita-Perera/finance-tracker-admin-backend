package com.finance.admin.service;

import com.finance.admin.model.Budget;
import com.finance.admin.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public Budget getBudgetById(Integer id) {
        return budgetRepository.findById(id).orElse(null);
    }

    public List<Budget> searchBudgetsByCategory(String category) {
        return budgetRepository.findByCategoryContainingIgnoreCase(category);
    }

    public List<Budget> searchBudgetsByUserId(Integer userId) {
        return budgetRepository.findByUserId(userId);
    }

    public List<Budget> searchBudgetsByUserIdAndCategory(Integer userId, String category) {
        return budgetRepository.findByUserIdAndCategoryContainingIgnoreCase(userId, category);
    }

}
