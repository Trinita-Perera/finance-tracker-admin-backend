package com.finance.admin.controller;

import com.finance.admin.model.Savings;
import com.finance.admin.service.SavingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/savings")
@CrossOrigin(origins = "http://localhost:3000")
public class SavingsController {

    @Autowired
    private SavingsService savingsService;

    @GetMapping
    public List<Savings> getAllSavings() {
        return savingsService.getAllSavings();
    }

    @GetMapping("/search")
    public List<Savings> searchSavings(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) String goalName
    ) {
        if (userId != null && goalName != null) {
            return savingsService.searchSavingsByUserIdAndGoalName(userId, goalName);
        } else if (userId != null) {
            return savingsService.searchSavingsByUserId(userId);
        } else if (goalName != null) {
            return savingsService.searchSavingsByGoalName(goalName);
        }
        return savingsService.getAllSavings();
    }
}
