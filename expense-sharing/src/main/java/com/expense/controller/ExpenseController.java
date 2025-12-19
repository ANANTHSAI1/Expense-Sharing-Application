package com.expense.controller;

import com.expense.model.Expense;
import com.expense.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Add expense to a group
    @PostMapping("/{groupId}")
    public Expense addExpense(
            @PathVariable("groupId") Long groupId,
            @RequestBody Expense expense
    ) {
        return expenseService.addExpense(groupId, expense);
    }

    // Get balances (who owes whom)
    @GetMapping("/balances")
    public Map<Long, Double> getBalances() {
        return expenseService.getBalances();
    }
}
