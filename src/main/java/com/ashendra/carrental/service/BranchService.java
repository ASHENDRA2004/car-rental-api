package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.BadRequestException;
import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.Branch;
import com.ashendra.carrental.repository.BranchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {

    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public List<Branch> getAll() {
        return branchRepository.findAll();
    }

    public Branch getById(Long id) {
        return branchRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Branch " + id + " not found"));
    }

    public Branch create(Branch branch) {
        validate(branch);
        branch.setId(null);
        return branchRepository.save(branch);
    }

    public Branch update(Long id, Branch branch) {
        getById(id);
        validate(branch);
        branch.setId(id);
        return branchRepository.save(branch);
    }

    public void delete(Long id) {
        getById(id);
        branchRepository.deleteById(id);
    }

    private void validate(Branch branch) {
        if (branch.getName() == null || branch.getName().isBlank()) {
            throw new BadRequestException("Branch name is required");
        }
        if (branch.getCity() == null || branch.getCity().isBlank()) {
            throw new BadRequestException("City is required");
        }
    }
}