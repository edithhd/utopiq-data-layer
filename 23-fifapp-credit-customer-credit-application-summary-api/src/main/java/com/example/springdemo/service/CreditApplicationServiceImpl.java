package com.example.springdemo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.springdemo.common.NotFoundException;
import com.example.springdemo.dao.CreditApplicationRepository;
import com.example.springdemo.dao.CustomerRepository;
import com.example.springdemo.dao.VehicleRepository;
import com.example.springdemo.dto.CreateCreditApplicationRequest;
import com.example.springdemo.dto.CreditApplicationResponse;
import com.example.springdemo.dto.CreditApplicationSummaryResponse;
import com.example.springdemo.dto.VehicleResponse;
import com.example.springdemo.entity.CreditApplication;
import com.example.springdemo.entity.Customer;
import com.example.springdemo.entity.Vehicle;

@Service
public class CreditApplicationServiceImpl implements CreditApplicationService {

    private final String status_submitted = "SUBMITTED";
    private final CreditApplicationRepository creditApplicationRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;


    public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
            CustomerRepository customerRepository, VehicleRepository vehicleRepository) {
        this.creditApplicationRepository = creditApplicationRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
        .orElseThrow(() -> new NotFoundException(request.getCustomerId()));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
        .orElseThrow(() -> new NotFoundException(request.getVehicleId()));

        CreditApplication creditApplication = new CreditApplication(
            customer,
            vehicle,
            request.getLoanAmount(),
            request.getTenorMonth(),
            status_submitted
        );

        CreditApplication savedCreditApplication = creditApplicationRepository.save(creditApplication);
        return toResponse(savedCreditApplication);
    }

    @Override
    public CreditApplicationResponse getCreditApplicationById(Long id) {
        return creditApplicationRepository.findById(id)
            .map(this::toResponse)
            .orElse(null);
    }

    
    @Override
    public List<CreditApplicationResponse> getAllCreditApplications(String status) {
        List <CreditApplication> creditApplications;

         if (status != null && !status.trim().isEmpty()) {
            creditApplications = creditApplicationRepository.findByStatusIgnoreCase(status);
        } else {
            creditApplications = creditApplicationRepository.findAll();
        }

        return creditApplications.stream()
            .map(this::toResponse)
            .toList();
    }
    
    @Override
    public CreditApplicationSummaryResponse getCreditApplicationSummary(Long id) {
        return creditApplicationRepository.findById(id)
            .map(this::toSummaryResponse)
            .orElse(null); 
    }
    
    private CreditApplicationResponse toResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();

        return new CreditApplicationResponse(
                creditApplication.getId(),
                customer.getId(),
                customer.getFullName(),
                vehicle.getId(),
                vehicle.getPlateNumber(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth(),
                creditApplication.getStatus()
        );
    }

    private CreditApplicationSummaryResponse toSummaryResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();
        String vehicleName = vehicle.getBrand() + " " + vehicle.getModel();

        return new CreditApplicationSummaryResponse(
                creditApplication.getId(),
                creditApplication.getStatus(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                vehicleName,
                vehicle.getPlateNumber(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth()
        );
    }

}
