package com.ashendra.carrental.service;

import com.ashendra.carrental.exception.NotFoundException;
import com.ashendra.carrental.model.Rental;
import com.ashendra.carrental.repository.CustomerRepository;
import com.ashendra.carrental.repository.RentalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;

    public RentalService(RentalRepository rentalRepository, CustomerRepository customerRepository) {
        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
    }

    public List<Rental> getAll() {
        return rentalRepository.findAll();
    }

    public Rental getById(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Rental " + id + " not found"));
    }

    public List<Rental> getByCustomer(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new NotFoundException("Customer " + customerId + " not found");
        }
        return rentalRepository.findByCustomerId(customerId);
    }
}