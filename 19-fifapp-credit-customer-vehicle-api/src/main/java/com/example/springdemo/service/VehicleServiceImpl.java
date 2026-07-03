package com.example.springdemo.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.springdemo.dao.VehicleRepository;
import com.example.springdemo.dto.CreateVehicleRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.dto.VehicleResponse;
import com.example.springdemo.entity.Customer;
import com.example.springdemo.entity.Vehicle;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        Vehicle vehicle = new Vehicle(
            null,
            request.getPlateNumber(),
            request.getBrand(),
            request.getModel(),
            request.getManufacturingYear(),
            LocalDateTime.now()      
        );

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return toResponse(savedVehicle);
    }

    @Override
    public VehicleResponse getVehicleById(Long id) {
        return vehicleRepository.findById(id)
            .map(this::toResponse)
            .orElse(null);
    }
    
    private VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
            vehicle.getId(),
            vehicle.getPlateNumber(),
            vehicle.getBrand(),
            vehicle.getModel(),
            vehicle.getManufacturingYear(),
            vehicle.getCreatedAt()
        );
    }
}
