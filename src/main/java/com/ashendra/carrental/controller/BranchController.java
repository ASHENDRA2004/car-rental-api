package com.ashendra.carrental.controller;

import com.ashendra.carrental.model.Branch;
import com.ashendra.carrental.service.BranchService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @Operation(summary = "Get all branches")
    @GetMapping
    public List<Branch> getAll() {
        return branchService.getAll();
    }

    @Operation(summary = "Get a branch by id")
    @GetMapping("/{id}")
    public Branch getById(@PathVariable Long id) {
        return branchService.getById(id);
    }

    @Operation(summary = "Create a new branch")
    @PostMapping
    public ResponseEntity<Branch> create(@RequestBody Branch branch) {
        Branch saved = branchService.create(branch);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(summary = "Update a branch")
    @PutMapping("/{id}")
    public Branch update(@PathVariable Long id, @RequestBody Branch branch) {
        return branchService.update(id, branch);
    }

    @Operation(summary = "Delete a branch")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        branchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}