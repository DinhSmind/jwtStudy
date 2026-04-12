package org.example.api.services;

import org.example.api.repositories.CustomerRepository;
import org.example.common.entity.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> list() {
        return customerRepository.list();
    }

    public Customer detail(Integer id) {
        return customerRepository.detail(id);
    }
}
