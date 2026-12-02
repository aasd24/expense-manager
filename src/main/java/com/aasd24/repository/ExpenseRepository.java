package com.aasd24.repository;

import com.aasd24.dto.ExpenseData;

public interface ExpenseRepository {
    void save(ExpenseData data);

    ExpenseData load();
}
