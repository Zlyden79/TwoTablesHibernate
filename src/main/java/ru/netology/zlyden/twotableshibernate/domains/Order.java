package ru.netology.zlyden.twotableshibernate.domains;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    @NonNull
    private LocalDate date;

    @JoinColumn(name = "customer_id")
    @ManyToOne(optional = false)
    @NonNull
    private Customer customer;

    @Column(name = "product_name")
    @NonNull
    private String productName;

    @NonNull
    private int amount;
}
