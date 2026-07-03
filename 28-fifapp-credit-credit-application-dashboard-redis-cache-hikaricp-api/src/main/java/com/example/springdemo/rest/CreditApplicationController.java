package com.example.springdemo.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.common.NotFoundException;
import com.example.springdemo.dto.CreateCreditApplicationRequest;
import com.example.springdemo.dto.CreditApplicationDashboardResponse;
import com.example.springdemo.dto.CreditApplicationResponse;
import com.example.springdemo.dto.CreditApplicationSummaryResponse;
import com.example.springdemo.service.CreditApplicationService;

@RestController
@RequestMapping("/api/credit-applications")
public class CreditApplicationController {

    private final CreditApplicationService creditApplicationService;

    public CreditApplicationController(CreditApplicationService creditApplicationService) {
        this.creditApplicationService = creditApplicationService;
    }
    
    @GetMapping("/{id}")
    public CreditApplicationResponse getCreditApplication(@PathVariable Long id) {
        CreditApplicationResponse creditApplication = creditApplicationService.getCreditApplicationById(id);
        if (creditApplication == null) {
            throw new NotFoundException(id);
        }

        return creditApplication;
    }

    @GetMapping
    public List<CreditApplicationResponse> getAllCreditApplications
    (@RequestParam(required = false) String status) {
        return creditApplicationService.getAllCreditApplications(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreditApplicationResponse addCreditApplication(@RequestBody CreateCreditApplicationRequest request) {
        return creditApplicationService.createCreditApplication(request);
    }

    @GetMapping("/{id}/summary")
    public CreditApplicationSummaryResponse getCreditApplicationSummary(@PathVariable Long id) {
        CreditApplicationSummaryResponse summary = creditApplicationService.getCreditApplicationSummary(id);
        if(summary == null) {
            throw new NotFoundException(id);
        }
        return summary;
    }
    
    @GetMapping("/dashboard")
    public CreditApplicationDashboardResponse getDashboard(@RequestParam Long branchId) {
        return creditApplicationService.getDashboard(branchId);
    }
    
    
}
