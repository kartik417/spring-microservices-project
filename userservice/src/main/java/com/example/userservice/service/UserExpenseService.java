package com.example.userservice.service;

import com.example.userservice.feign.ExpenseClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserExpenseService {

    @Autowired
    private ExpenseClient expenseClient;

    private static final String EXPENSE_SERVICE = "expenseServiceCB";

    @CircuitBreaker(name = EXPENSE_SERVICE, fallbackMethod = "fallbackGetExpenses")
    public Object getUserExpenses(Long userId) {
        return expenseClient.getExpensesByUser(userId);
    }

    // Fallback method
    public Object fallbackGetExpenses(Long userId, Throwable t) {
        return "Expense Service is temporarily unavailable. Please try again later.";
    }
}
