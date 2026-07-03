package com.example.springdemo.entity;

import java.time.LocalDateTime;


import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @JsonProperty("plate_number")
    private String plateNumber;

    @NotNull
    private String brand;
    
    @NotNull
    private String model;
    
    @NotNull
    @JsonProperty("manufacturing_year")
    private int manufacturingYear;

    @NotNull
    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    public Vehicle(@NotNull String plateNumber, @NotNull String brand, @NotNull String model,
            @NotNull int manufacturingYear, @NotNull LocalDateTime createdAt) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
        this.createdAt = createdAt;
    }
}
