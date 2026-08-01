package com.diligent.expensetracker.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.diligent.expensetracker.model.Expense;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // Add Expense
    public Expense save(Expense expense) {

        expense.setId(idGenerator.getAndIncrement());

        expenses.add(expense);

        return expense;
    }

    // Get All Expenses
    public List<Expense> findAll() {
        return expenses;
    }

    // Find By Id
    public Optional<Expense> findById(Long id) {
        return expenses.stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst();
    }

    // Find By Category
    public List<Expense> findByCategory(String category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Delete Expense
    public void delete(Expense expense) {
        expenses.remove(expense);
    }
}