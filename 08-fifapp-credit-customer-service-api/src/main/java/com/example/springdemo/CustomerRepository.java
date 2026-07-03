package com.example.springdemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;

@Repository
public class CustomerRepository {
    private Long nextId = 4L;
    List<Customer> customers = new ArrayList<>();

    public CustomerRepository(){
        customers.add(new Customer(1L, "kayla", "31756660099887722", "081313131313"));
        customers.add(new Customer(2L, "bennett", "31446660099887722", "081212121212"));
        customers.add(new Customer(3L, "fadhly", "12275660099887722", "081414141414"));
    }

    public List<Customer> findAll() {
        return new ArrayList<>(this.customers);
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customers.stream()
        .filter(customer -> customer.getId().equals(id))
        .findFirst();
    }

    public CustomerResponse saveCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer(
            nextId,
            request.getFullName(),
            request.getIdentityNumber(),
            request.getPhoneNumber()
        );
        customers.add(customer);
        
        CustomerResponse response = new CustomerResponse();
        response.setId(nextId);
        response.setFullName(request.getFullName());
        response.setIdentityNumber(request.getIdentityNumber());
        response.setPhoneNumber(request.getPhoneNumber());
        
        nextId++;
        return response;
    }
    
}
