package org.example.repository;

import org.example.model.Expense;

import java.util.ArrayList;

public record ExpenseData(int nextId, ArrayList<Expense> expenses) {
    public ExpenseData() {
        this(1, new ArrayList<Expense>());
    }
}
