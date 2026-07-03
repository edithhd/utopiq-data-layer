package com.example.springdemo.dto;

import java.math.BigDecimal;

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

    private Long branchId;

    private String plateNumber;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    private String status;
}
