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
public class DashboardGroupResponse {
    private String label;

    private Long applicationCount;

    private BigDecimal totalLoanAmount;
}
