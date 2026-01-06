package com.example.atm_machine.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class UserEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(unique = true)
    private String cardNumber;


    @Column
    private String pin;

    @Column
    private double balance;

    @Column
    private boolean active;
}
