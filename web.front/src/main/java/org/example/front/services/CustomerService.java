package org.example.front.services;

import org.example.common.entity.Customer;
import org.example.front.repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getList(String token) {
       return customerRepository.getList(token);
    }

    public Customer getCustomer(String token, Integer id) {
        return customerRepository.getDetail(token,id);
    }
}
