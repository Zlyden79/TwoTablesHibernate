package ru.netology.zlyden.twotableshibernate.services;

import org.springframework.stereotype.Service;
import ru.netology.zlyden.twotableshibernate.domains.Customer;
import ru.netology.zlyden.twotableshibernate.domains.Order;
import ru.netology.zlyden.twotableshibernate.repositories.CustomersRepository;
import ru.netology.zlyden.twotableshibernate.repositories.OrdersRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final CustomersRepository customersRepository;
    private final OrdersRepository ordersRepository;

    public SearchService(CustomersRepository customersRepository, OrdersRepository ordersRepository) {
        this.customersRepository = customersRepository;
        this.ordersRepository = ordersRepository;
    }

    public List<String> getProductNames(String name) {
        List<Customer> customers = customersRepository.getAllCustomers().stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .toList();
        List<Order> orders = ordersRepository.getAllOrders().stream()
                .filter(o -> customers.contains(o.getCustomer()))
                .toList();
        List<String> productNames = orders.stream()
                .map(o -> o.getProductName())
                .toList();
        return productNames;
    }
}
