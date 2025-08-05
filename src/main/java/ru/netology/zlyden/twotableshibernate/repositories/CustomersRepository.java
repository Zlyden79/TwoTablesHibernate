package ru.netology.zlyden.twotableshibernate.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.zlyden.twotableshibernate.domains.Customer;

import java.util.List;

@Repository
public class CustomersRepository {
    @PersistenceContext
    EntityManager em;

    public List<Customer> getAllCustomers(){
        List<Customer> customers = em.createQuery("SELECT c FROM Customer c").getResultList();
        return customers;
    }

    @Transactional
    public Customer createCustomer(Customer customer) {
        em.persist(customer);
        return customer;
    }
}
