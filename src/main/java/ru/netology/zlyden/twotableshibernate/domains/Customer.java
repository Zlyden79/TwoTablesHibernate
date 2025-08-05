package ru.netology.zlyden.twotableshibernate.domains;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name="customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    @NonNull
    @Column(name = "name", length = 50)
    private String name;

    @NonNull
    @Column(name = "surname", length = 50)
    private String surname;

    @Column(name = "age")
    private int age;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;
}
