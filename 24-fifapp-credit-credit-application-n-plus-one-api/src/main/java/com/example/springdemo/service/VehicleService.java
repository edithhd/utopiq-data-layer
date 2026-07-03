package com.example.springdemo.service;

import org.springframework.stereotype.Service;

import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CreateVehicleRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.dto.VehicleResponse;

public interface VehicleService {
    VehicleResponse createVehicle(CreateVehicleRequest request);
    VehicleResponse getVehicleById(Long id);
}
