package com.example.springdemo.dto;

import java.math.BigDecimal;

import com.example.springdemo.entity.Customer;
import com.example.springdemo.entity.Vehicle;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCreditApplicationRequest {
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Long customerId;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "loan_amount")
    private BigDecimal loanAmount;

    @Column(name = "tenor_month")
    private Integer tenorMonth;
}
