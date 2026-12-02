package com.aasd24;

import com.aasd24.manager.AppManager;
import com.aasd24.manager.ExpenseManager;
import com.aasd24.repository.ExpenseRepository;
import com.aasd24.repository.JsonExpenseRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.databind.exc.InvalidFormatException;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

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
    }
}