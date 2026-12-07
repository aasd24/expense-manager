package com.aasd24.dto;

import com.aasd24.model.Expense;

import java.util.ArrayList;
import java.util.List;

public record ExpenseData(int nextId, List<Expense> expenses) {
    public ExpenseData() {
        this(1, new ArrayList<>());
    }
}
