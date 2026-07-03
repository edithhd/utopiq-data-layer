package com.example.springdemo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springdemo.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
