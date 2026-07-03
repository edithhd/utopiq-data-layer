package com.example.springdemo.dto;

import java.math.BigDecimal;

import com.example.springdemo.entity.Customer;
import com.example.springdemo.entity.Vehicle;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplicationResponse {

    private Long id;

    private Long customerId;

    private String customerName;

    private Long vehicleId;

    private String plateNumber;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    private String status;
}
