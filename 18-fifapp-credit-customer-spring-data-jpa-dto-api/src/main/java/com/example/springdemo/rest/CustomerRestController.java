package com.example.springdemo.rest;

import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.common.NotFoundException;
import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.entity.Customer;
import com.example.springdemo.service.CustomerService;
import com.example.springdemo.service.CustomerServiceImpl;

import jakarta.validation.Valid;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;



@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

   private final CustomerService customerService;

   public CustomerRestController(CustomerService customerService) {
    this.customerService = customerService;
   }
    
    // get customer by id
    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(@PathVariable Long id) {
        CustomerResponse customer = customerService.getCustomerById(id);
        if(customer == null) {
            throw new NotFoundException(id);
        }
        return customer;
    }

    // create new customer
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse addCustomer(@RequestBody CreateCustomerRequest request) {
        return customerService.createCustomer(request);
    }

    
}
