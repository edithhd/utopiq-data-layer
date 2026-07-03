package com.example.springdemo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class SpringdemoController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Helloooowww";
    }
    
    @GetMapping("/api/customers/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return new Customer(id, 
            "Budi Santoso", 
            "3171010101900001", 
            "081234567890");
    }
}
