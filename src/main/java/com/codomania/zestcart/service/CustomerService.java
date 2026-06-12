package com.codomania.zestcart.service;

import com.codomania.zestcart.model.Customer;
import com.codomania.zestcart.repository.CustomerRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {


    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long customerId) {
        return customerRepo.findById(customerId).orElse(null);
    }

    public void deleteCustomerById(Long customerId) {
        customerRepo.deleteById(customerId);
    }

    public Customer updateCustomer(Long customerId, Customer customer) {

        customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer does not exist with id " + customerId));

        customer.setId(customerId);
        return customerRepo.save(customer);
    }
}
