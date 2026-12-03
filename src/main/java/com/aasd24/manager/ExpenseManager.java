package com.aasd24.manager;

import com.aasd24.dto.ExpenseCreateRequest;
import com.aasd24.dto.ExpenseData;
import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import com.aasd24.repository.ExpenseRepository;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

@Component
public class ExpenseManager {
    private int nextId;
    private final ArrayList<Expense> expenses;

    private final ExpenseRepository repository;

    public ExpenseManager(ExpenseRepository expenseRepository) {
        this.repository = expenseRepository;

        ExpenseData data = expenseRepository.load();
        this.expenses = data.expenses();
        this.nextId = data.nextId();
    }

    public void save() throws JacksonException {
        this.repository.save(new ExpenseData(this.nextId, this.expenses));
    }

    @Deprecated
    public boolean addExpense(BigDecimal amount, String description, ExpenseCategory category) {
        if (amount.compareTo(new BigDecimal(0)) <= 0) {
            return false;
        }

        expenses.add(new Expense(this.nextId, description, amount, category));
        this.nextId += 1;
        return true;
    }

    public Expense addExpense(String description, BigDecimal amount, ExpenseCategory category) {
        Expense expense = new Expense(this.nextId++, description, amount, category);
        expenses.add(expense);

        return expense;
    }

    public List<Expense> getExpenses() {
        return List.copyOf(expenses);
    }

    @Deprecated
    public List<Expense> getExpensesByPredicate(Predicate<Expense> predicate) {
        return expenses.stream()
                .filter(predicate)
                .toList();
    }

    @Deprecated
    public List<Expense> getExpensesByCategory(ExpenseCategory category) {
        return this.getExpensesByPredicate((expense) -> expense.getCategory() == category);
    }

    @Deprecated
    public Optional<Expense> getExpenseById(int id) {
        return expenses.stream()
                .filter((expense) -> expense.getId() == id)
                .findFirst();
    }

    public boolean removeExpense(int id) {
        return expenses.removeIf(expense ->
                expense.getId() == id
        );
    }

    public int getNextId() {
        return this.nextId;
    }
}
