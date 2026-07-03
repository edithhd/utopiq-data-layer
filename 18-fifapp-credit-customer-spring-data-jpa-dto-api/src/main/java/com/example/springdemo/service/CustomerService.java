package com.example.springdemo.service;

import java.util.List;

import com.example.springdemo.dto.CreateCustomerRequest;
import com.example.springdemo.dto.CustomerResponse;
import com.example.springdemo.entity.Customer;


public interface CustomerService {
    CustomerResponse getCustomerById(Long id);
    CustomerResponse createCustomer(CreateCustomerRequest request);
}


// YANG LAMA
// public class CustomerService{

//     private Long nextId = 4L;
//     private final List<Customer> customers = new ArrayList<>();
//     private final CustomerDAO customerDAO;

//     public CustomerServiceImpl(CustomerRepository customerRepository){
//         this.customerRepository = customerRepository;
//     }
  
//     public List<CustomerResponse> getCustomers(){
//         return customerRepository.findAll().stream()
//         .map(this::toResponse)
//         .collect(Collectors.toList());
//     }

//     public CustomerResponse getCustomerById(Long id) {
//          return customerRepository.getCustomerById(id)
//          .map(this::toResponse)
//          .orElseThrow(() -> new NotFoundException
//          ("Customer dengan ID " + id + " tidak ditemukan"));
//     }

//     public CustomerResponse saveCustomer(CreateCustomerRequest request) {
//         return customerRepository.saveCustomer(request);
//     }

//     private CustomerResponse toResponse(Customer customer) {
//         CustomerResponse response = new CustomerResponse();

//         response.setId(customer.getId());
//         response.setFullName(customer.getFullName());
//         response.setIdentityNumber(customer.getIdentityNumber());
//         response.setPhoneNumber(customer.getPhoneNumber());

//         return response;
//     }

// }
