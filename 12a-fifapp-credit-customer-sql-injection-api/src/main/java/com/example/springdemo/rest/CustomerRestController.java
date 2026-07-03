package com.example.springdemo.rest;

import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.common.CreateCustomerRequest;
import com.example.springdemo.common.CustomerResponse;
import com.example.springdemo.common.NotFoundException;
import com.example.springdemo.entity.Customer;
import com.example.springdemo.service.CustomerService;
import com.example.springdemo.service.CustomerServiceImpl;

import jakarta.validation.Valid;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

   private final CustomerService customerService;

   public CustomerRestController(CustomerService customerService) {
    this.customerService = customerService;
   }
    
    // get customer by id
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        Customer customer = customerService.findById(id);
        if(customer == null) {
            throw new NotFoundException(id);
        }
        return customer;
    }

    // get all customers
    @GetMapping
    public List<Customer> findAll(){
        return customerService.findAll();
    }

    // create new customer
    // @PostMapping
    // public ResponseEntity<CustomerResponse> saveCustomer(@Valid @RequestBody CreateCustomerRequest request) {
    //     CustomerResponse response = customerService.saveCustomer(request);
    //     return new ResponseEntity<>(response, HttpStatus.CREATED);
    // }

    @GetMapping("/search/before")
    public List<Customer> searchBefore(@RequestParam String fullName) {
        return customerService.findByFullNameBefore(fullName);
        // testing
        // curl.exe -G 'http://localhost:8080/api/customers/search/before' `
        // --data-urlencode "fullName=Budi Santoso' OR '1'='1' -- "
    }
    
    @GetMapping("/search/after")
    public List<Customer> searchAfter(@RequestParam String fullName) {
        return customerService.findByFullNameAfter(fullName);
        // testing
        // curl.exe -G 'http://localhost:8080/api/customers/search/after' `
        // --data-urlencode "fullName=Budi Santoso' OR '1'='1' -- "
    }

}
