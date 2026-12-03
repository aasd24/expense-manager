package com.aasd24.manager;
import com.aasd24.model.Expense;
import com.aasd24.model.ExpenseCategory;
import com.aasd24.service.ExpenseService;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class AppManager {
    char[] commands = {'l', 'a', 'r', 'x'};
    char lastCommand = 'l';

    ExpenseManager manager;
    ExpenseService service;
    Scanner scanner = new Scanner(System.in);
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public AppManager(ExpenseManager expenseManager, ExpenseService service) {
        this.manager = expenseManager;
        this.service = service;
    }

    public void run() {
        System.out.println("Welcome to expense manager.");
        while (this.lastCommand != 'x') {
            System.out.print("Please select a command to run: ");

            for (char command : this.commands) {
                System.out.print(command + " ");
            }

            char commandToRun = this.getCommand();

            this.scanner.nextLine();
            switch (commandToRun) {
                case 'l' -> this.listExpenses();
                case 'a' -> this.addExpense();
                case 'r' -> this.removeExpense();
                case 'x' -> this.exit();
                default -> System.out.println("Please select a valid command.");
            }
        }
    }

    char getCommand() {
        char character = this.scanner.next().charAt(0);
        this.lastCommand = character;
        return character;
    }

    void listExpenses() {
        List<Expense> expenses;

        System.out.println("[0] ALL");
        int printableIndex = 1;
        for (ExpenseCategory category : ExpenseCategory.values()) {
            System.out.printf("[%d] %s%n", printableIndex, category.name());
            printableIndex += 1;
        }

        System.out.print("Please select a category to filter by, otherwise, select [0] ALL. > ");
        int index = Integer.parseInt(this.scanner.next());

        if (index == 0) {
            expenses = this.service.getExpenses();
        } else {
            expenses = this.service.getExpensesByCategory(ExpenseCategory.values()[index - 1]);
        }

        System.out.println("\n=== EXPENSES === \n");
        for (Expense expense : expenses) {
            System.out.printf("[%d] - %s %s %.2f PLN (%s)%n",
                    expense.getId(),
                    expense.getDescription(),
                    expense.getCategory(),
                    expense.getAmount(),
                    expense.getDate().format(this.dateTimeFormatter)
                    );
        }

        BigDecimal total = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.printf("TOTAL: %.02f PLN%n", total);

        System.out.print("\n");
    }

    void addExpense() {
        try {
            String description = "";

            while (description.isBlank()) {
                System.out.print("Type in the description of the expense. > ");
                description = this.scanner.nextLine();
            }

            System.out.print("Type in the cost of the expense. > ");
            BigDecimal cost = new BigDecimal(this.scanner.nextLine());

            int currentCategory = 1;
            for (ExpenseCategory category : ExpenseCategory.values()) {
                System.out.println("[" + currentCategory + "] " + category);
                currentCategory += 1;
            }

            int categoryId = -1;
            while (categoryId < 0 || categoryId > ExpenseCategory.values().length) {
                System.out.print("Type in the number of the category to assign to the expense. > ");
                categoryId = Integer.parseInt(this.scanner.nextLine()) - 1;
            }

            ExpenseCategory category = ExpenseCategory.values()[categoryId];

            try {
                this.service.createExpense(description, cost, category);
                System.out.println("Successfully added new expense '" + description + "' with cost " + cost + " PLN");
                this.saveData();
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Could not add new expense.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Could not add new expense.");
        } catch (Exception e) {
            System.out.println("An error occurred. Could not add new expense.");
        }

    }

    void removeExpense() {
        List<Expense> expenses = this.service.getExpenses();

        if (expenses.isEmpty()) {
            System.out.println("You have no expenses registered. Add them using the 'a' command.");
            return;
        }

        for (Expense expense : expenses) {
            System.out.println(" [" + expense.getId() + "] " + expense.getDescription() + " " + expense.getAmount() + " PLN");
        }

        System.out.print("Type in the id of the expense you want to remove. > ");

        try {
            int id = this.scanner.nextInt();

            boolean isSuccess = this.manager.removeExpense(id);

            if (!isSuccess) {
                System.out.println("Could not find expense with id " + id + ".");
            }

            boolean saveSuccess = this.saveData();
            if (saveSuccess) {
                System.out.println("Successfully removed expense with id " + id + ".");
            }

        } catch (Exception e) {
            System.out.println("An error occurred. Could not remove expense.");
        }

    }

    private boolean saveData() {
        try {
            this.manager.save();
            return true;
        } catch (JacksonException e) {
            System.out.println("Failed to save data. " + e.getMessage());
            return false;
        }
    }

    void exit() {
        this.saveData();
        System.out.println("Quit the expense manager.");
    }
}
