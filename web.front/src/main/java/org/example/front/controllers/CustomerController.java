package org.example.front.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.common.entity.Customer;
import org.example.common.form.customer.SearchForm;
import org.example.front.services.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/search")
    public String list(Model model, @ModelAttribute("searchForm") SearchForm form, HttpSession session) {

        String token = (String) session.getAttribute("jwtToken");

        List<Customer> results = customerService.getList(token).stream()
                .filter(a ->
                        (form.getName() == null
                        || a.getName().toLowerCase().contains(form.getName().toLowerCase()))
                        && (form.getGenders() == null
                        || form.getGenders().isEmpty()
                        || form.getGenders().contains(a.getGender().getName()))
                        &&
                        (form.getAge() == null
                        || a.getAge().equals(form.getAge())))
                .toList();

        model.addAttribute("results", results);
        return "customer/list";
    }

    @GetMapping("/{id}")
    public String detail(Model model, HttpSession session, @PathVariable Integer id){
        String token = (String) session.getAttribute("jwtToken");
        Customer customer = customerService.getCustomer(token,id);
        model.addAttribute("customer",customer);
        return "customer/detail";
    }

}
