package com.example.expenseservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.expenseservice.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

    List<Expense> findByUserId(Long userId);
}
