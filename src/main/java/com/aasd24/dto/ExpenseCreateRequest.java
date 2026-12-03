package com.aasd24.dto;

import com.aasd24.model.ExpenseCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ExpenseCreateRequest(
        @NotNull
        @Positive
        BigDecimal amount,

        @NotBlank
        String description,

        @NotNull
        ExpenseCategory category
) {}
