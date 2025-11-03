package com.example.userservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "EXPENSESERVICE")  // same name as registered in Eureka
public interface ExpenseClient {

    @GetMapping("/expenses/user/{userId}")
    Object getExpensesByUser(@PathVariable Long userId);
}
