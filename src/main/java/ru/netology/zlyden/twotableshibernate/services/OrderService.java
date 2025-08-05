package ru.netology.zlyden.twotableshibernate.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.zlyden.twotableshibernate.domains.Order;
import ru.netology.zlyden.twotableshibernate.repositories.OrdersRepository;

import java.util.List;

@Service
public class OrderService {
    private final OrdersRepository ordersRepository;

    @Autowired
    public OrderService(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
        ordersRepository.initRepository();
    }

    public List<Order> getAllOrders() {
        return ordersRepository.getAllOrders();
    }

    public Order createOrder(Order order){
        return  ordersRepository.createOrder(order);
    }
}
