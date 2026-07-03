package com.example.springdemo;

import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.service.CustomerService;

import jakarta.validation.Valid;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/api/customers")
public class SpringdemoController {
   private final CustomerService customerService;

   public SpringdemoController(CustomerService customerService) {
    this.customerService = customerService;
   }
    
    // get customer by id
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {
        return new ResponseEntity<>(customerService.getCustomerById(id), HttpStatus.OK);
    }

    // get all customers\
    @GetMapping
    public List<CustomerResponse> getCustomers(){
        return customerService.getCustomers();
    }

    // create new customer
    @PostMapping
    public ResponseEntity<CustomerResponse> saveCustomer(@Valid @RequestBody CreateCustomerRequest request) {
        CustomerResponse response = customerService.saveCustomer(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
}
