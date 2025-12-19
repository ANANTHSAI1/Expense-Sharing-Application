package com.expense.service;

import com.expense.model.Expense;
import com.expense.model.GroupEntity;
import com.expense.model.Split;
import com.expense.model.User;
import com.expense.repository.ExpenseRepository;
import com.expense.repository.GroupRepository;
import com.expense.repository.SplitRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepo;
    private final GroupRepository groupRepo;
    private final SplitRepository splitRepo;

    public ExpenseService(
            ExpenseRepository expenseRepo,
            GroupRepository groupRepo,
            SplitRepository splitRepo
    ) {
        this.expenseRepo = expenseRepo;
        this.groupRepo = groupRepo;
        this.splitRepo = splitRepo;
    }

    public Expense addExpense(Long groupId, Expense expense) {

        GroupEntity group = groupRepo.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        if (group.getMembers() == null || group.getMembers().isEmpty()) {
            throw new RuntimeException("Group has no members");
        }

        if (expense.getPaidBy() == null) {
            throw new RuntimeException("paidBy cannot be null");
        }

        expense.setGroup(group);
        Expense savedExpense = expenseRepo.save(expense);

        int members = group.getMembers().size();
        double share = expense.getTotalAmount() / members;

        for (User user : group.getMembers()) {
            if (!user.getId().equals(expense.getPaidBy())) {
                Split split = new Split();
                split.setExpense(savedExpense);
                split.setUserId(user.getId());
                split.setAmount(share);
                splitRepo.save(split);
            }
        }
        return savedExpense;
    }

    public Map<Long, Double> getBalances() {
        Map<Long, Double> balances = new HashMap<>();

        splitRepo.findAll().forEach(split -> {
            balances.put(
                    split.getUserId(),
                    balances.getOrDefault(split.getUserId(), 0.0) + split.getAmount()
            );
        });
        return balances;
    }
}
