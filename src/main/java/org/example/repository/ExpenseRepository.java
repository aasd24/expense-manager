package org.example.repository;

public interface ExpenseRepository {
    void save(ExpenseData data);

    ExpenseData load();
}
