package com.ashendra.carrental.repository;

import com.ashendra.carrental.model.Customer;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCustomerRepository extends InMemoryCrudStore<Customer> implements CustomerRepository {

    public InMemoryCustomerRepository() {
        save(new Customer(1L, "Amelia Brown", "amelia.brown@example.com", "07700900001", "BROWN801015AB1CD"));
        save(new Customer(2L, "Oliver Smith", "oliver.smith@example.com", "07700900002", "SMITH902203OS2EF"));
        save(new Customer(3L, "Priya Patel", "priya.patel@example.com", "07700900003", "PATEL855120PP3GH"));
        save(new Customer(4L, "James Wilson", "james.wilson@example.com", "07700900004", "WILSO791108JW4IJ"));
        save(new Customer(5L, "Sofia Garcia", "sofia.garcia@example.com", "07700900005", "GARCI960514SG5KL"));
    }
}