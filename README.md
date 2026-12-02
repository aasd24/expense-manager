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

**GET** ``/api/v1/expenses``

Retrieve details of all the available expenses.

**GET** ``/api/v1/expenses/{id}``

Retrieve details of an expense with a specific id. 

## Planned future improvements

- Migrate from JSON storage to a relational database
- Introduce a Spring Boot REST API
- Implement more comprehensive tests
  
### Made with ♥️ by aasd24