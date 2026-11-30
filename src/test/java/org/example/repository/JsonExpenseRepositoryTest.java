package org.example.repository;

import org.example.model.Expense;
import org.example.model.ExpenseCategory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JsonExpenseRepositoryTest {

    private final File file = new File("test.json");

    @AfterEach
    void afterEach() throws IOException {
        Files.deleteIfExists(file.toPath());
    }

    @Test
    void save_createsFileUponSaving() {
        ExpenseRepository repository = new JsonExpenseRepository("test.json");

        ArrayList<Expense> expenses = new ArrayList<Expense>();
        ExpenseData data = new ExpenseData(expenses.size() + 1, expenses);
        repository.save(data);

        assertTrue(file.exists());
    }

    @Test
    void load_handlesEmptyFile() throws IOException {
        ExpenseRepository repository = new JsonExpenseRepository("test.json");

        file.createNewFile();

        ExpenseData data = repository.load();
        assertAll(
                () -> assertEquals(1, data.nextId()),
                () -> assertEquals(0, data.expenses().size())
        );
    }

    @Test
    void load_handlesLoadingWithData() {
        ExpenseRepository repository = new JsonExpenseRepository("test.json");

        ArrayList<Expense> expenses = new ArrayList<Expense>();
        expenses.add(new Expense(1, "expense 1", BigDecimal.ONE, ExpenseCategory.OTHER));
        ExpenseData data = new ExpenseData(expenses.size() + 1, expenses);
        repository.save(data);

        ExpenseData loadedData = repository.load();
        Expense expense = loadedData.expenses().getFirst();
        assertAll(
                () -> assertEquals(2, loadedData.nextId()),
                () -> assertEquals(1, expense.getId()),
                () -> assertEquals("expense 1", expense.getDescription()),
                () -> assertEquals(BigDecimal.ONE, expense.getAmount()),
                () -> assertEquals(ExpenseCategory.OTHER, expense.getCategory())
        );
    }
}
