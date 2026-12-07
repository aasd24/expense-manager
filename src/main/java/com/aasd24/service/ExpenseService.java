package com.aasd24.service;

import com.aasd24.dto.ExpenseData;
import com.aasd24.manager.ExpenseManager;
import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import com.aasd24.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private final ExpenseManager manager;
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseManager expenseManager, ExpenseRepository expenseRepository) {
        this.repository = expenseRepository;
        this.manager = expenseManager;
    }

    private void save() {
        this.repository.save(new ExpenseData(
                this.manager.getNextId(),
                this.manager.getExpenses()
        ));
    }

    public List<Expense> getExpenses() {
        return this.manager.getExpenses();
    }

    public List<Expense> getExpensesByCategory(ExpenseCategory category) {
        return this.manager.getExpenses()
                .stream()
                .filter(expense -> expense.getCategory() == category)
                .toList();
    }

    public Optional<Expense> getExpenseById(int id) {
        return this.manager.getExpenses()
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

        Expense expense = this.manager.addExpense(description, amount, category);
        this.save();
        return expense;
    }

    public Optional<Expense> deleteExpense(int id) {
        Optional<Expense> expense = this.getExpenseById(id);

        if (expense.isEmpty()) {
            return Optional.empty();
        }

        this.manager.removeExpense(id);
        this.save();
        return expense;
    }
}
