package ru.netology.zlyden.twotableshibernate.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.zlyden.twotableshibernate.domains.Customer;
import ru.netology.zlyden.twotableshibernate.repositories.CustomersRepository;

import java.util.List;

@Service
public class CustomerService {
    private final CustomersRepository customersRepository;

    @Autowired
    public CustomerService(CustomersRepository customersRepository) {
        this.customersRepository = customersRepository;
    }

    public List<Customer> getAllCustomers(){
        return  customersRepository.getAllCustomers();
    }

    public Customer createCustomer(Customer customer){
        return  customersRepository.createCustomer(customer);
    }
}
