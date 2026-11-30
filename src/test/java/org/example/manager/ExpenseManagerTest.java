package org.example.manager;

import org.example.model.ExpenseCategory;
import org.example.repository.JsonExpenseRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ExpenseManagerTest {

    @Test
    @DisplayName("getExpenseCount returns zero on an empty file")
    void getExpenseCount_returnsZeroWhenEmpty() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        assertEquals(0, manager.getExpenses().size());
    }

    @Test
    @DisplayName("getExpenseCount returns one on a file with a single expense entry added")
    void getExpenseCount_returnsOneWhenAddedNewExpense() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertEquals(1, manager.getExpenses().size());
    }

    @Test
    @DisplayName("getExpenseCount returns zero on adding and removing the same expense entry")
    void getExpenseCount_returnsZeroWhenAddedAndRemovedExpense() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        manager.removeExpense(1);

        assertEquals(0, manager.getExpenses().size());
    }

    @Test
    @DisplayName("removeExpense returns true when removing an expense that exists")
    void removeExpense_removesExpenseCorrectlyThatExists() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertTrue(manager.removeExpense(1));
    }

    @Test
    @DisplayName("removeExpense returns false when removing an expense that doesn't exist")
    void removeExpense_runsCorrectlyOnExpenseThatDoesntExist() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        manager.addExpense(BigDecimal.valueOf(10), "description", ExpenseCategory.OTHER);
        assertFalse(manager.removeExpense(2));
    }

    @Test
    @DisplayName("getExpenseByCategory correctly filters expenses by category")
    void getExpenseByCategory_correctlyFiltersExpenses() {
        ExpenseManager manager = new ExpenseManager(new JsonExpenseRepository("empty"));

        manager.addExpense(BigDecimal.valueOf(10), "description 1", ExpenseCategory.OTHER);
        manager.addExpense(BigDecimal.TWO, "description 2", ExpenseCategory.FOOD);

        assertEquals(1, manager.getExpensesByCategory(ExpenseCategory.FOOD).size());
        assertEquals(1, manager.getExpensesByCategory(ExpenseCategory.OTHER).size());
        assertEquals(0, manager.getExpensesByCategory(ExpenseCategory.EDUCATION).size());
        assertEquals(0, manager.getExpensesByCategory(ExpenseCategory.TRANSPORT).size());
    }
}
