package com.aasd24.repository;

import com.aasd24.dto.ExpenseData;
import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JsonExpenseRepositoryTest {

    @TempDir
    Path tempDir;

    private String fileName = "test.json";

    private JsonExpenseRepository repository;

    @BeforeEach
    void setup() {
        Path file = tempDir.resolve(fileName);

        this.repository = new JsonExpenseRepository(file);
    }

    @Test
    void save_createsFileUponSaving() {
        ArrayList<Expense> expenses = new ArrayList<>();
        ExpenseData data = new ExpenseData(0, expenses);
        this.repository.save(data);

        assertTrue(Files.exists(tempDir.resolve(fileName)));
    }

    @Test
    void load_handlesEmptyFile(){
        ExpenseData data = this.repository.load();

        assertAll(
                () -> assertEquals(1, data.nextId()),
                () -> assertEquals(0, data.expenses().size())
        );
    }

    @Test
    void load_handlesLoadingWithData() {
        ArrayList<Expense> expenses = new ArrayList<Expense>();
        expenses.add(new Expense(1, "expense 1", BigDecimal.ONE, ExpenseCategory.OTHER));
        ExpenseData data = new ExpenseData(expenses.size() + 1, expenses);

        this.repository.save(data);

        ExpenseData loadedData = repository.load();
        Expense expense = loadedData.expenses().get(0);

        assertAll(
                () -> assertEquals(2, loadedData.nextId()),
                () -> assertEquals(1, expense.getId()),
                () -> assertEquals("expense 1", expense.getDescription()),
                () -> assertEquals(BigDecimal.ONE, expense.getAmount()),
                () -> assertEquals(ExpenseCategory.OTHER, expense.getCategory())
        );
    }
}
