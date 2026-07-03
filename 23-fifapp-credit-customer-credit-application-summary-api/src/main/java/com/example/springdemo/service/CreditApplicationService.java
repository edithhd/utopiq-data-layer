package com.example.springdemo.service;

import java.util.List;

import com.example.springdemo.dto.CreateCreditApplicationRequest;
import com.example.springdemo.dto.CreditApplicationResponse;
import com.example.springdemo.dto.CreditApplicationSummaryResponse;
import com.example.springdemo.entity.CreditApplication;

public interface CreditApplicationService {
    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);
    CreditApplicationResponse getCreditApplicationById(Long id);
    List<CreditApplicationResponse> getAllCreditApplications(String status);
    CreditApplicationSummaryResponse getCreditApplicationSummary(Long id);
}
