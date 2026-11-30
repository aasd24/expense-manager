package org.example.manager;
import org.example.repository.ExpenseData;
import org.example.model.Expense;
import org.example.model.ExpenseCategory;
import org.example.repository.ExpenseRepository;
import tools.jackson.core.JacksonException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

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

    public boolean addExpense(BigDecimal amount, String description, ExpenseCategory category) {
        if (amount.compareTo(new BigDecimal(0)) <= 0) {
            return false;
        }

        expenses.add(new Expense(this.nextId, description, amount, category));
        this.nextId += 1;
        return true;
    }

    public List<Expense> getExpenses() {
        return List.copyOf(expenses);
    }

    private List<Expense> getExpensesByPredicate(Predicate<Expense> predicate) {
        return List.copyOf(expenses.stream()
                .filter(predicate)
                .toList()
        );
    }

    public List<Expense> getExpensesByCategory(ExpenseCategory category) {
        return this.getExpensesByPredicate((expense) -> expense.getCategory() == category);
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
