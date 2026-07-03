package com.example.springdemo.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse {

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
}
