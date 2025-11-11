package com.finance.admin.repository;

import com.finance.admin.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Integer> {
    List<Budget> findByUserId(Integer userId);
    List<Budget> findByCategoryContainingIgnoreCase(String category);
    List<Budget> findByUserIdAndCategoryContainingIgnoreCase(Integer userId, String category);

}
