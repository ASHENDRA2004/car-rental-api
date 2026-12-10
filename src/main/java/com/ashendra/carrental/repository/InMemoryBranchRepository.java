package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Branch;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBranchRepository extends InMemoryCrudStore<Branch> implements BranchRepository {

    public InMemoryBranchRepository() {
        save(new Branch(1L, "London Central", "London", "10 Oxford Street"));
        save(new Branch(2L, "Manchester Piccadilly", "Manchester", "25 Station Approach"));
        save(new Branch(3L, "Birmingham New Street", "Birmingham", "5 Navigation Street"));
        save(new Branch(4L, "Leeds City", "Leeds", "40 Wellington Street"));
        save(new Branch(5L, "Bristol Temple Meads", "Bristol", "12 Victoria Street"));
    }
}