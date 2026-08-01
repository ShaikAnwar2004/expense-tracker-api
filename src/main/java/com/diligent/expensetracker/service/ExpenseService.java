package com.diligent.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.diligent.expensetracker.exception.ExpenseNotFoundException;
import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    // Add Expense
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Get Expenses By Category
    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findByCategory(category);
    }

    // Calculate Total Expenses
    public Double getTotalExpenses() {
        return expenseRepository.findAll()
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Calculate Total By Category
    public Double getTotalByCategory(String category) {
        return expenseRepository.findByCategory(category)
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Delete Expense
public void deleteExpense(Long id) {

    Expense expense = expenseRepository.findById(id)
            .orElseThrow(() ->
                    new ExpenseNotFoundException("Expense with ID " + id + " not found."));

    expenseRepository.delete(expense);
}
}
