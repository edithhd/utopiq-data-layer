package com.example.springdemo.common;

public class NotFoundException extends RuntimeException {
    public NotFoundException(Long id) {
        super("Data with id " + id + " not found.");
    }
}