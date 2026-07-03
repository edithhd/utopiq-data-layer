package com.example.springdemo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springdemo.Customer;
import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.exception.NotFoundException;

@Service
public class CustomerService {

    private Long nextId = 4L;
    List<Customer> customers = new ArrayList<>();

    public CustomerService(){
        customers.add(new Customer(1L, "kayla", "31756660099887722", "081313131313"));
        customers.add(new Customer(2L, "bennett", "31446660099887722", "081212121212"));
        customers.add(new Customer(3L, "fadhly", "12275660099887722", "081414141414"));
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
        throw new NotFoundException("Customer not found");
    }

    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer(
            nextId,
            request.getFullName(),
            request.getIdentityNumber(),
            request.getPhoneNumber()
        );
        nextId++;
        customers.add(customer);

        CustomerResponse response = new CustomerResponse();
        response.setId(nextId);
        response.setFullName(request.getFullName());
        response.setIdentityNumber(request.getIdentityNumber());
        response.setPhoneNumber(request.getPhoneNumber());

        return response;
    }

}
