package com.finance.admin.controller;

import com.finance.admin.model.Expense;
import com.finance.admin.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Integer id) {
        return expenseService.getExpenseById(id);
    }

    @GetMapping("/search")
    public List<Expense> searchExpenses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String date) {
        if (category != null && date != null) {
            return expenseService.searchExpensesByCategoryAndDate(category, date);
        } else if (category != null) {
            return expenseService.searchExpensesByCategory(category);
        } else if (date != null) {
            return expenseService.searchExpensesByCategoryAndDate(category, date);
        }
        return expenseService.getAllExpenses();
    }

}
