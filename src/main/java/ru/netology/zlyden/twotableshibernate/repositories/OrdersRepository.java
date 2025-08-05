package ru.netology.zlyden.twotableshibernate.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.zlyden.twotableshibernate.domains.Customer;
import ru.netology.zlyden.twotableshibernate.domains.Order;

import java.time.LocalDate;
import java.util.List;

@Repository
public class OrdersRepository {
    @PersistenceContext
    EntityManager em;

    public List<Order> getAllOrders() {
        List<Order> orders = em.createQuery("SELECT o FROM Order o").getResultList();
        return orders;
    }

    @Transactional
    public Order createOrder(Order order) {
        em.persist(order);
        return order;
    }

    @Transactional
    public void initRepository(){
        LocalDate date1 = LocalDate.of(2024, 12, 31);
        LocalDate date2 = LocalDate.of(2025, 1, 31);

        Customer customer1 = new Customer().builder().name("alexey").surname("Bogomolov").age(44).phoneNumber("+79173412345").build();
        Customer customer2 = new Customer().builder().name("Alexey").surname("Orlov").age(45).phoneNumber("+79173454321").build();
        Customer customer3 = new Customer().builder().name("ALEXEY").surname("Mirin").age(44).phoneNumber("+79173454329").build();
        Customer customer4 = new Customer().builder().name("Vasiliy").surname("Stepanov").age(58).phoneNumber("+79271378965").build();
        Customer customer5 = new Customer().builder().name("Vasiliy").surname("Utkin").age(19).phoneNumber("+79271378966").build();

        em.persist(customer1);
        em.persist(customer2);
        em.persist(customer3);
        em.persist(customer4);
        em.persist(customer5);

        Order order1 = new Order().builder().date(date1).customer(customer1).productName("Ель искуственная").amount(1).build();
        Order order2 = new Order().builder().date(date1).customer(customer2).productName("Ель натуральная").amount(3).build();
        Order order3 = new Order().builder().date(date1).customer(customer3).productName("Игрушка ёлочная Медведь").amount(10).build();
        Order order4 = new Order().builder().date(date1).customer(customer4).productName("Презервативы Visit 3шт").amount(1).build();
        Order order5 = new Order().builder().date(date2).customer(customer5).productName("Презервативы Visit 12шт").amount(1).build();

        em.persist(order1);
        em.persist(order2);
        em.persist(order3);
        em.persist(order4);
        em.persist(order5);
    }
}
