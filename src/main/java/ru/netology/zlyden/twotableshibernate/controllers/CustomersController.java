package ru.netology.zlyden.twotableshibernate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.netology.zlyden.twotableshibernate.domains.Customer;
import ru.netology.zlyden.twotableshibernate.services.CustomerService;

import java.util.List;


@RestController
@RequestMapping("/customers")
public class CustomersController {
    private final CustomerService customerServce;

    @Autowired
    public CustomersController(CustomerService customerServce) {
        this.customerServce = customerServce;
    }

    @GetMapping
    public List<Customer> getCustomers() {
        return customerServce.getAllCustomers();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerServce.createCustomer(customer);
    }
}