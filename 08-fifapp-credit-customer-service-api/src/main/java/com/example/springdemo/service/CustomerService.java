package com.example.springdemo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.springdemo.Customer;
import com.example.springdemo.CustomerRepository;
import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.exception.NotFoundException;

@Service
public class CustomerService {

    // private Long nextId = 4L;
    private final List<Customer> customers = new ArrayList<>();
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }
  
    public List<CustomerResponse> getCustomers(){
        return customerRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
         return customerRepository.getCustomerById(id)
         .map(this::toResponse)
         .orElseThrow(() -> new NotFoundException
         ("Customer dengan ID " + id + " tidak ditemukan"));
    }

    public CustomerResponse saveCustomer(CreateCustomerRequest request) {
        return customerRepository.saveCustomer(request);
    }

    private CustomerResponse toResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();

        response.setId(customer.getId());
        response.setFullName(customer.getFullName());
        response.setIdentityNumber(customer.getIdentityNumber());
        response.setPhoneNumber(customer.getPhoneNumber());

        return response;
    }

}
