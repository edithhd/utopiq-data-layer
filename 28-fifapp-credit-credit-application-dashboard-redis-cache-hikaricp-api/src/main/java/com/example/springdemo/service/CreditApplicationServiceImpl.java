package com.example.springdemo.service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.springdemo.common.NotFoundException;
import com.example.springdemo.dao.CreditApplicationRepository;
import com.example.springdemo.dao.CustomerRepository;
import com.example.springdemo.dao.VehicleRepository;
import com.example.springdemo.dto.CreateCreditApplicationRequest;
import com.example.springdemo.dto.CreditApplicationDashboardResponse;
import com.example.springdemo.dto.CreditApplicationResponse;
import com.example.springdemo.dto.CreditApplicationSummaryResponse;
import com.example.springdemo.dto.DashboardGroupResponse;
import com.example.springdemo.entity.CreditApplication;
import com.example.springdemo.entity.Customer;
import com.example.springdemo.entity.Vehicle;

@Service
public class CreditApplicationServiceImpl implements CreditApplicationService {

    private final String status_submitted = "SUBMITTED";
    private final CreditApplicationRepository creditApplicationRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final DashboardCacheService dashboardCacheService;
    private static final Long DEFAULT_BRANCH_ID = 10L;
    private static final Logger log = LoggerFactory.getLogger(CreditApplicationServiceImpl.class);


    public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
            CustomerRepository customerRepository, VehicleRepository vehicleRepository, DashboardCacheService dashboardCacheService) {
        this.creditApplicationRepository = creditApplicationRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.dashboardCacheService = dashboardCacheService;
    }

    @Override
    public CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
        .orElseThrow(() -> new NotFoundException(request.getCustomerId()));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
        .orElseThrow(() -> new NotFoundException(request.getVehicleId()));

        CreditApplication creditApplication = new CreditApplication(
            null,
            customer,
            vehicle,
            request.getBranchId(),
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
            creditApplications = creditApplicationRepository.findByStatusWithCustomerAndVehicle(status);
        } else {
            creditApplications = creditApplicationRepository.findAllWithCustomerAndVehicle();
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
                creditApplication.getBranchId(),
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

    @Override
    public CreditApplicationDashboardResponse getDashboard(Long branchId) {

        long startTime = System.nanoTime();

        CreditApplicationDashboardResponse cachedDashboard = dashboardCacheService.get(branchId);

        if(cachedDashboard != null) {
            log.info("[DASHBOARD SERVICE] branchId={} source=redis elapsedMs={}",
                    branchId,
                    elapsedMs(startTime));
            return cachedDashboard;
        }

        return loadDashboardFromDatabase(branchId);
    }
    
    @Override
    public CreditApplicationDashboardResponse loadDashboardFromDatabase(Long branchId) {
        long startTime = System.nanoTime();
        Object[] summary = unwrapSingleRow(creditApplicationRepository.calculateDashboardSummary(branchId));

        CreditApplicationDashboardResponse dashboard = new CreditApplicationDashboardResponse(
                branchId,
                toLong(summary[0]),
                toBigDecimal(summary[1]),
                toBigDecimal(summary[2]),
                toBigDecimal(summary[3]),
                toBigDecimal(summary[4]),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByStatus(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByTenorMonth(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByVehicleBrand(branchId))
        );

        log.info("[DATABASE QUERY] dashboard aggregation branchId={} queryCount=4 elapsedMs={}",
                branchId,
                elapsedMs(startTime));
        return dashboard;
    }

    private Long getBranchIdOrDefault(Long branchId) {
        if (branchId == null) {
            return DEFAULT_BRANCH_ID;
        }

        return branchId;
    }


    private long elapsedMs(long startTime) {
        return Duration.ofNanos(System.nanoTime() - startTime).toMillis();
    }

    

    // private Long getBranchIdOrDefault(Long branchId) {
    //     if (branchId == null) {
    //         return DEFAULT_BRANCH_ID;
    //     }

    //     return branchId;
    // }

    private List<DashboardGroupResponse> toDashboardGroups(List<Object[]> rows) {
        return rows.stream()
                .map(row -> new DashboardGroupResponse(
                        String.valueOf(row[0]),
                        toLong(row[1]),
                        toBigDecimal(row[2])
                ))
                    .toList();
        }

        private Object[] unwrapSingleRow(Object result) {
            if (result instanceof Object[] row && row.length == 1 && row[0] instanceof Object[] nestedRow) {
                return nestedRow;
            }

            return (Object[]) result;
        }

    private Long toLong(Object value) {
        if (value instanceof BigInteger bigInteger) {
            return bigInteger.longValue();
        }

        if (value instanceof Number number) {
            return number.longValue();
        }

        return Long.valueOf(String.valueOf(value));
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        }

        if (value instanceof BigInteger bigInteger) {
            return new BigDecimal(bigInteger);
        }

        if (value instanceof Number number) {
            return BigDecimal.valueOf(number.doubleValue());
        }

        return new BigDecimal(String.valueOf(value));
    }


}
