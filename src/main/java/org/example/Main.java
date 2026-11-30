package org.example;

import org.example.manager.AppManager;
import org.example.manager.ExpenseManager;
import org.example.repository.ExpenseRepository;
import org.example.repository.JsonExpenseRepository;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.databind.exc.InvalidFormatException;

public class Main {
    public static void main(String[] args) {
        ExpenseRepository repository = new JsonExpenseRepository();
        
        ExpenseManager expenseManager = null;
        
        try {
            expenseManager = new ExpenseManager(repository);
        } catch (InvalidFormatException e) {
            System.out.println("Invalid data stored in file. " + e.getMessage());
            System.exit(1);
        } catch (JacksonIOException e) {
            System.out.println("Failed to load data in file. " + e.getMessage());
            System.exit(1);
        }

        AppManager app = new AppManager(expenseManager);

        app.run();
        
        // 26.11.2026
        // implement expensemanager <-> expenserepository <-> expensedata connection DONE
        // learn and write jUnit 5 tests
    }
}