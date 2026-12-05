package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.enun.CustomerEmployeeType;
import com.ibuildsoftware.stock.model.CustomerEmployee;
import com.ibuildsoftware.stock.repository.CustomerEmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerEmployeeService {

    private final CustomerEmployeeRepository customerEmployeeRepository;

    public CustomerEmployeeService(CustomerEmployeeRepository customerEmployeeRepository) {
        this.customerEmployeeRepository = customerEmployeeRepository;
    }

    public List<CustomerEmployee> findAllByCustomerEmployeeType(
            CustomerEmployeeType customerEmployeeType) {
        return customerEmployeeRepository.findAllByCustomerEmployeeType(customerEmployeeType);
    }

    public Optional<CustomerEmployee> findByPersonId(Long personId) {
        return customerEmployeeRepository.findByPersonId(personId);
    }

    public Optional<CustomerEmployee> findByUserId(Long userId) {
        return customerEmployeeRepository.findByUserId(userId);
    }

    public boolean existsByPersonId(Long personId) {
        return customerEmployeeRepository.existsByPersonId(personId);
    }

    public boolean existsByUserId(Long userId) {
        return customerEmployeeRepository.existsByUserId(userId);
    }
}
