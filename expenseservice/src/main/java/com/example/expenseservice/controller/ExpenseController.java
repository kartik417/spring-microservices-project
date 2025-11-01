package com.example.expenseservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.expenseservice.entity.Expense;
import com.example.expenseservice.service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping
    public List<Expense> allExpenses() {
        return expenseService.getAllExpenses();
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense e) {
        return expenseService.saveExpense(e);
    }
    @GetMapping("/user/{userId}")
    public List<Expense> getExpensesByUserId(@PathVariable Long userId) {
        return expenseService.getExpensesByUserId(userId);
    }
    

    // 👇 Fetch user info from User Service
    @GetMapping("/{id}/user")
    public Object getExpenseWithUser(@PathVariable Long id) {
        Expense e = expenseService.getById(id);
        Object user = restTemplate.getForObject("http://localhost:8081/users/" + e.getUserId(), Object.class);
        return Map.of("expense", e, "user", user);
    }
}
