package com.expense.controller;

import com.expense.model.GroupEntity;
import com.expense.repository.GroupRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/groups")
public class GroupController {

    private final GroupRepository repo;

    public GroupController(GroupRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public GroupEntity create(@RequestBody GroupEntity group) {
        return repo.save(group);
    }
}
