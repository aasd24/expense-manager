package com.aasd24.repository;

import com.aasd24.model.Expense;

import java.util.ArrayList;

public record ExpenseData(int nextId, ArrayList<Expense> expenses) {
    public ExpenseData() {
        this(1, new ArrayList<Expense>());
    }
}
