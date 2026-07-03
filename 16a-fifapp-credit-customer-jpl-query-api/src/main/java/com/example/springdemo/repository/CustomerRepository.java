package com.example.springdemo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.springdemo.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query
    ("""
       select customer
       from Customer customer  
       where customer.email = :email   
    """)
    Optional<Customer> findByEmailUsingJpql(@Param("email") String email);

}
