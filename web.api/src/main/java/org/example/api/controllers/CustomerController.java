package org.example.api.controllers;

import org.example.api.services.CustomerService;
import org.example.common.entity.Customer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/list")
    public List<Customer> list(){
        return customerService.list();
    }

    @GetMapping("/{id}")
    public Customer detail(@PathVariable Integer id){
        return customerService.detail(id);
    }
}
