package com.aasd24.manager;

import com.aasd24.model.ExpenseCategory;
import com.aasd24.repository.JsonExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ExpenseManagerTest {

    @TempDir Path tempDir;

    private ExpenseManager manager;

    @BeforeEach
    void setup() {
        Path file = tempDir.resolve("test.json");

        this.manager = new ExpenseManager(
                new JsonExpenseRepository(file)
        );
    }

    @Test
    @DisplayName("getExpenseCount returns zero on an empty file")
    void getExpenseCount_returnsZeroWhenEmpty() {
        assertEquals(0, this.manager.getExpenses().size());
    }

    @Test
    @DisplayName("getExpenseCount returns one on a file with a single expense entry added")
    void getExpenseCount_returnsOneWhenAddedNewExpense() {
        this.manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertEquals(1, this.manager.getExpenses().size());
    }

    @Test
    @DisplayName("getExpenseCount returns zero on adding and removing the same expense entry")
    void getExpenseCount_returnsZeroWhenAddedAndRemovedExpense() {
        this.manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        this.manager.removeExpense(1);

        assertEquals(0, this.manager.getExpenses().size());
    }

    @Test
    @DisplayName("removeExpense returns true when removing an expense that exists")
    void removeExpense_removesExpenseCorrectlyThatExists() {
        this.manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertTrue(this.manager.removeExpense(1));
    }

    @Test
    @DisplayName("removeExpense returns false when removing an expense that doesn't exist")
    void removeExpense_runsCorrectlyOnExpenseThatDoesntExist() {
        this.manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertFalse(this.manager.removeExpense(2));
    }

    @Test
    @DisplayName("getExpenseByCategory correctly filters expenses by category")
    void getExpenseByCategory_correctlyFiltersExpenses() {
        this.manager.addExpense(BigDecimal.valueOf(10), "description 1", ExpenseCategory.OTHER);
        this.manager.addExpense(BigDecimal.valueOf(2), "description 2", ExpenseCategory.FOOD);

        assertEquals(1, this.manager.getExpensesByCategory(ExpenseCategory.FOOD).size());
        assertEquals(1, this.manager.getExpensesByCategory(ExpenseCategory.OTHER).size());
        assertEquals(0, this.manager.getExpensesByCategory(ExpenseCategory.EDUCATION).size());
        assertEquals(0, this.manager.getExpensesByCategory(ExpenseCategory.TRANSPORT).size());
    }
}
