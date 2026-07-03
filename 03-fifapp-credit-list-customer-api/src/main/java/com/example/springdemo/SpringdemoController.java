package com.example.springdemo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class SpringdemoController {
    private final List<Customer> customers = List.of(
        new Customer(1L, "kayla", "31756660099887722", "081313131313"),
        new Customer(2L, "bennett", "31446660099887722", "081212121212"),
        new Customer(3L, "fadhly", "12275660099887722", "081414141414")
    );

    @GetMapping("/api/hello")
    public String hello() {
        return "Helloooowww";
    }
    
    // get customer by id
    @GetMapping("/api/customers/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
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

    // get all customers
    @GetMapping("api/customers")
    public List<Customer> getCustomers(){
        return customers;
    }
}
