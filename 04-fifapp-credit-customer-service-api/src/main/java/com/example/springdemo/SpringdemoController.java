package com.example.springdemo;

import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.service.CustomerService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class SpringdemoController {
   private CustomerService customerService;

    @GetMapping("/api/hello")
    public String hello() {
        return customerService.hello();
    }
    
    // get customer by id
    @GetMapping("/api/customers/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // get all customers
    @GetMapping("api/customers")
    public List<Customer> getCustomers(){
        return customerService.getCustomers();
    }
}
