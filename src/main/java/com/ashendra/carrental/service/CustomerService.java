package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.BadRequestException;
import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.Customer;
import com.ashendra.carrental.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer " + id + " not found"));
    }

    public Customer create(Customer customer) {
        validate(customer);
        customer.setId(null);
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer customer) {
        getById(id);
        validate(customer);
        customer.setId(id);
        return customerRepository.save(customer);
    }

    public void delete(Long id) {
        getById(id);
        customerRepository.deleteById(id);
    }

    private void validate(Customer customer) {
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new BadRequestException("Name is required");
        }
        if (customer.getEmail() == null || !customer.getEmail().contains("@")) {
            throw new BadRequestException("A valid email is required");
        }
    }
}