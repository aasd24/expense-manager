package com.aasd24.controller;

import com.aasd24.dto.ExpenseCreateRequest;

import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import com.aasd24.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getExpenses(
            @RequestParam(required = false) ExpenseCategory category
    ) {
        if (category == null) {
            return ResponseEntity.ok(this.service.getExpenses());
        } else {
            return ResponseEntity.ok(this.service.getExpensesByCategory(category));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable int id) {
        return this.service.getExpenseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(
            @Valid
            @RequestBody
            ExpenseCreateRequest request
    ) {
        Expense expense = this.service.createExpense(
                request.description(),
                request.amount(),
                request.category()
        );

        URI location = URI.create("/api/v1/expenses/" + expense.getId());

        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable int id) {
        Optional<Expense> result = this.service.deleteExpense(id);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }
 }
