# expense-tracker

An expense tracking application built with Java and Spring Boot, exposing a RESTful API for managing expenses.

This application allows users to track their personal expenses, organize them into categories, and persist their data locally using JSON files.

## Current features

- Add and remove expenses
- Categorize expenses
- List recorded expenses
- Interact with the application through a RESTful API
- Persistent JSON storage

## Technologies

- Java 21
- Spring Boot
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

### API

Manage expenses through the REST API.

#### GET ``/api/v1/expenses``

Retrieve details of all the available expenses.

*Request supports an optional query parameter ``category`` to filter by a category.*

#### GET ``/api/v1/expenses/{id}``

Retrieve details of an expense with a specific ID. 

#### POST ``/api/v1/expenses``

Create a new expense and return its resource location in the ``Location`` header.

| Field  | Type       | Required | Description             |
|--------|------------|----------|-------------------------|
| amount | BigDecimal | Yes      | Expense cost (must be positive)|
| description        | String           | Yes         | Expense description                   |
| category | ExpenseCategory | Yes| Expense category|

#### Example:

```json
{
  "amount": 25.50,
  "description": "English From Scratch - Learning Guide Book",
  "category": "EDUCATION"
}
```

Returns ``201 Created`` when provided parameters are correct and the expense is successfully created, otherwise returns ``400 Bad Request``

#### DELETE ``/api/v1/expenses/{id}``

Delete an expense by its ID.

Returns ``204 No Content`` if the expense exists and is successfully removed, otherwise returns ``404 Not Found``.

### Terminal (Deprecated)

Use available commands (``l``ist, ``a``dd, ``r``emove, ``e``xit) to manage expenses through the command line interface.

## Planned future improvements

- Migrate from JSON storage to a relational database
- Expand the REST API to support more features
- Implement more comprehensive tests
  
### Made with ♥️ by aasd24