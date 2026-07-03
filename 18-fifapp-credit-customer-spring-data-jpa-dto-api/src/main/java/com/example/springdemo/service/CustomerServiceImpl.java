package com.example.springdemo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.springdemo.dao.CustomerRepository;
import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    @Override
    public CustomerResponse getCustomerById(Long id) {
        return customerRepository.findById(id)
        .map(this::toResponse)
        .orElse(null);
    }

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer(
            null,
            request.getFullName(),
            request.getPhoneNumber(),
            request.getEmail()
        );

        Customer savedCustomer = customerRepository.save(customer);
        return toResponse(savedCustomer);
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
            customer.getId(),
            customer.getFullName(),
            customer.getPhoneNumber(),
            customer.getEmail()
        );
    }
}
