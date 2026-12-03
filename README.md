# expense-tracker

A command line expense tracking application written in Java.

This application allows users to track their personal expenses, organize them into categories, and persist their data locally using JSON files.

## Current features

- Add and remove expenses
- Categorize expenses
- List recorded expenses
- Track expense amounts
- Persistent JSON storage

## Technologies

- Java 21
- Maven
- Jackson (JSON Serialization / Deserialization)
- JUnit 5 (Unit Testing)

## Getting started

### Requirements

- Java 21 or newer
  
Maven is not required globally, the project includes Maven Wrapper.

### Build

#### Linux (bash, zsd, fish)
```bash
./mvnw clean verify
```

#### Windows (Powershell)
```powershell
.\mvnw.cmd clean verify
```

#### Run
```bash
java -jar ./target/expense-tracker.jar
```

## Usage

### Terminal

Use available commands (``l``ist, ``a``dd, ``r``emove, ``e``xit) to manage expenses through the command line interface.

### API (Experimental)

Manage expenses through the REST API.

``GET /api/v1/expenses``

Retrieve details of all the available expenses.

*Request supports an optional query parameter ``category`` to filter by a category.*

``GET /api/v1/expenses/{id}``

Retrieve details of an expense with a specific id. 

``POST /api/v1/expenses``

Creates a new expense, and returns its resource location in the ``Location`` header.

| Field  | Type       | Required | Description             |
|--------|------------|----------|-------------------------|
| amount | BigDecimal | Yes      | Expense cost (must be positive)|
| description        | String           | Yes         | Expense description                   |
| category | ExpenseCategory | Yes| Expense category|

Example:

```json
{
  "amount": 25.50,
  "description": "English From Scratch - Learning Guide Book",
  "category": "EDUCATION"
}
```

Response: ``201 Created``

## Planned future improvements

- Migrate from JSON storage to a relational database
- Introduce a Spring Boot REST API
- Implement more comprehensive tests
  
### Made with ♥️ by aasd24