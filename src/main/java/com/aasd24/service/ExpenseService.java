package com.aasd24.service;

import com.aasd24.dto.ExpenseCreateRequest;
import com.aasd24.manager.ExpenseManager;
import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private final ExpenseManager expenseManager;

    public ExpenseService(ExpenseManager expenseManager) {
        this.expenseManager = expenseManager;
    }

    public List<Expense> getExpenses() {
        return this.expenseManager.getExpenses();
    }

    public List<Expense> getExpensesByCategory(ExpenseCategory category) {
        return this.expenseManager.getExpenses()
                .stream()
                .filter(expense -> expense.getCategory() == category)
                .toList();
    }

    public Optional<Expense> getExpenseById(int id) {
        return this.expenseManager.getExpenses()
                .stream()
                .filter(expense -> expense.getId() == id)
                .findFirst();
    }

    public Expense createExpense(
            String description,
            BigDecimal amount,
            ExpenseCategory category
    ) throws IllegalArgumentException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Expense amount must be positive");
        }

        Expense expense = this.expenseManager.addExpense(description, amount, category);
        this.expenseManager.save();
        return expense;
    }
}
