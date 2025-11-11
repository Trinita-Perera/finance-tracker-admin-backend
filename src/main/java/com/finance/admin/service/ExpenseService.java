package com.finance.admin.service;

import com.finance.admin.model.Expense;
import com.finance.admin.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Integer id) {
        return expenseRepository.findById(id).orElse(null);
    }

    public List<Expense> searchExpensesByCategory(String category) {
        return expenseRepository.findByCategoryContainingIgnoreCase(category);
    }

    public List<Expense> searchExpensesByCategoryAndDate(String category, String date) {
        return expenseRepository.findByCategoryContainingIgnoreCaseAndExpenseDate(category, date);
    }
}
