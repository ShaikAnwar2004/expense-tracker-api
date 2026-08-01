# Smart Expense Tracker API

## About the Project

This is a simple REST API built using Java and Spring Boot to manage personal expenses. The application allows users to add, view, filter, calculate totals, and delete expenses. The data is stored in memory, so no database is required.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses for a specific category
- Delete an expense
- Input validation
- Exception handling
- Unit testing with JUnit

## Technologies Used

- Java
- Spring Boot
- Maven
- JUnit 5

## How to Run the Project

### Clone the repository

```bash
git clone <repository-url>
```

### Move to the project folder

```bash
cd expense-tracker-api
```

### Install dependencies

```bash
mvn clean install
```

### Start the application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

## Running the Tests

```bash
mvn test
```

---

# API Endpoints

## 1. Add Expense

**POST**

```
http://localhost:8080/expenses
```

Request Body

```json
{
  "title": "Lunch",
  "amount": 250,
  "category": "Food",
  "date": "2026-08-01"
}
```

---

## 2. View All Expenses

**GET**

```
http://localhost:8080/expenses
```

---

## 3. Filter Expenses by Category

**GET**

```
http://localhost:8080/expenses?category=Food
```

---

## 4. Calculate Total Expenses

**GET**

```
http://localhost:8080/expenses/total
```

---

## 5. Calculate Total Expenses by Category

**GET**

```
http://localhost:8080/expenses/total?category=Food
```

---

## 6. Delete an Expense

**DELETE**

```
http://localhost:8080/expenses/{id}
```

Example

```
http://localhost:8080/expenses/1
```

## Validation

The application validates incoming requests before processing them.

- Title cannot be empty.
- Amount must be greater than zero.
- Category cannot be empty.
- Date is required.

## Notes

This project uses in-memory storage, so all data will be cleared whenever the application is restarted.