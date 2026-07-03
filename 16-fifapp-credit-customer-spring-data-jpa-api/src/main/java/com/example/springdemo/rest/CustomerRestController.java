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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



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
    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    // update customer data
    @PutMapping
    public Customer updateCustomer(@RequestBody Customer customer) {
        Customer existingCustomer = customerService.findById(customer.getId());
        if(existingCustomer == null) {
            throw new NotFoundException(customer.getId());
        }
        return customerService.save(customer);
    }
    
    // delete customer
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        Customer customer = customerService.findById(id);
        if(customer == null) {
            throw new NotFoundException(id);
        }
        customerService.deleteById(id);
        return "Deleted customer id: " + id;
    }
}
