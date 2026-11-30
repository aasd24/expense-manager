package com.aasd24.repository;

public interface ExpenseRepository {
    void save(ExpenseData data);

    ExpenseData load();
}
