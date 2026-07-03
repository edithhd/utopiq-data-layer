package com.example.springdemo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.springdemo.CreateCustomerRequest;
import com.example.springdemo.Customer;

public class CustomerService {

    private Long nextId = 4L;
    
    private final List<Customer> customers = List.of(
        new Customer(1L, "kayla", "31756660099887722", "081313131313"),
        new Customer(2L, "bennett", "31446660099887722", "081212121212"),
        new Customer(3L, "fadhly", "12275660099887722", "081414141414")
    );

    public String hello() {
        return "Helloooowww";
    }

    public List<Customer> getCustomers(){
        return customers;
    }

    public Customer getCustomerById(Long id) {
        for (Customer customer : customers) {
            if(customer.getId().equals(id)) {
                return customer;
            }
        }
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Customer not found"
        );
    }

    public Customer createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer(
            nextId,
            request.getFullName(),
            request.getIdentityNumber(),
            request.getPhoneNumber()
        );
        
        nextId++;
        customers.add(customer);

        return customer;
    }

}
