package com.diligent.expensetracker.service;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;

public class ExpenseServiceTest {

    private ExpenseService expenseService;

    @BeforeEach
    void setUp() {
        expenseService = new ExpenseService();

        ExpenseRepository repository = new ExpenseRepository();

        // Inject repository manually for testing
        try {
            var field = ExpenseService.class.getDeclaredField("expenseRepository");
            field.setAccessible(true);
            field.set(expenseService, repository);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testAddExpense() {

        Expense expense = new Expense(
                null,
                "Lunch",
                250.0,
                "Food",
                LocalDate.now());

        Expense saved = expenseService.addExpense(expense);

        assertNotNull(saved.getId());
        assertEquals("Lunch", saved.getTitle());
    }

    @Test
    void testGetTotalExpenses() {

        expenseService.addExpense(new Expense(
                null,
                "Lunch",
                200.0,
                "Food",
                LocalDate.now()));

        expenseService.addExpense(new Expense(
                null,
                "Petrol",
                500.0,
                "Travel",
                LocalDate.now()));

        assertEquals(700.0, expenseService.getTotalExpenses());
    }

    @Test
    void testDeleteExpense() {

        Expense expense = expenseService.addExpense(new Expense(
                null,
                "Shopping",
                800.0,
                "Shopping",
                LocalDate.now()));

        expenseService.deleteExpense(expense.getId());

        assertTrue(expenseService.getAllExpenses().isEmpty());
    }
}
