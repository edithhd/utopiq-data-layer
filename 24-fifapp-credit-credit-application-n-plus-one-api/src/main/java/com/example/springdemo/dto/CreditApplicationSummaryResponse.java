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
public class CreditApplicationSummaryResponse {
    private Long id;

    private String status;

    private String customerName;

    private String customerPhoneNumber;

    private String vehicleName;

    private String plateNumber;

    private BigDecimal loanAmount;

    private Integer tenorMonth;
}
