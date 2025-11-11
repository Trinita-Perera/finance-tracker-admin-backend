package com.finance.admin.repository;

import com.finance.admin.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    List<Expense> findByCategoryContainingIgnoreCase(String category);
    List<Expense> findByCategoryContainingIgnoreCaseAndExpenseDate(String category, String expenseDate);

}
