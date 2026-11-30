package org.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Expense {
    private final int id;
    private final String description;
    private final BigDecimal amount;
    private final ExpenseCategory category;
    private final LocalDateTime date;

    public Expense(int id, String description, BigDecimal amount, ExpenseCategory category) {
        this(id, description, amount, category, LocalDateTime.now());
    }

    public Expense(
            @JsonProperty("id") int id,
            @JsonProperty("description") String description,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("category") ExpenseCategory category,
            @JsonProperty("date") LocalDateTime date
    ) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.id = id;
        this.date = date;
    }

    public String getDescription() {
        return this.description;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public ExpenseCategory getCategory() {
        return this.category;
    }

    public int getId() {
        return this.id;
    }

    public LocalDateTime getDate() {
        return this.date;
    }
}
