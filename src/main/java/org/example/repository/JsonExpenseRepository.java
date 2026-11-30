package org.example.repository;

import org.example.model.Expense;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.InvalidFormatException;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class JsonExpenseRepository implements ExpenseRepository {
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final String fileName;

    public JsonExpenseRepository() {
        this("expenses.json");
    }

    public JsonExpenseRepository(String name) {
        this.fileName = name;
    }

    public void save(ExpenseData data) throws JacksonException {
        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(Path.of(this.fileName), data);
    }

    public ExpenseData load() throws InvalidFormatException, JacksonIOException {
        JsonNode node = objectMapper.readTree(Path.of(this.fileName));

        if (node.isEmpty()) {
            return new ExpenseData(1, new ArrayList<Expense>());
        }

        return objectMapper.treeToValue(node, ExpenseData.class);
    }
}
