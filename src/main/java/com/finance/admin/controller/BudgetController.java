package com.finance.admin.controller;

import com.finance.admin.model.Budget;
import com.finance.admin.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@CrossOrigin(origins = "http://localhost:3000") // add CORS for frontend connection if needed
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @GetMapping
    public List<Budget> getAllBudgets() {
        return budgetService.getAllBudgets();
    }

    @GetMapping("/{id}")
    public Budget getBudgetById(@PathVariable Integer id) {
        return budgetService.getBudgetById(id);
    }

    @GetMapping("/search")
    public List<Budget> searchBudgets(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) String category
    ) {
        System.out.println("DEBUG userId: " + userId + ", category: " + category);
        if (userId != null && category != null) {
            return budgetService.searchBudgetsByUserIdAndCategory(userId, category);
        } else if (userId != null) {
            return budgetService.searchBudgetsByUserId(userId);
        } else if (category != null) {
            return budgetService.searchBudgetsByCategory(category);
        }
        return budgetService.getAllBudgets();
    }

}
