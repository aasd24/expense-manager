package com.aasd24.repository;

import com.aasd24.dto.ExpenseData;
import org.springframework.stereotype.Repository;
import tools.jackson.core.JacksonException;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.InvalidFormatException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

@Repository
public class JsonExpenseRepository implements ExpenseRepository {
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final Path filePath;

    public JsonExpenseRepository() {
        this(Path.of("expenses.json"));
    }

    public JsonExpenseRepository(Path path) {
        this.filePath = path;
    }

    public void save(ExpenseData data) throws JacksonException {
        System.out.println("Saving");
        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(this.filePath, data);
    }

    public ExpenseData load() throws InvalidFormatException, JacksonIOException {
        if (!Files.exists(this.filePath)) {
            return new ExpenseData(1, new ArrayList<>());
        }

        JsonNode node = objectMapper.readTree(this.filePath);

        if (node.isEmpty()) {
            return new ExpenseData(1, new ArrayList<>());
        }

        return objectMapper.treeToValue(node, ExpenseData.class);
    }
}
