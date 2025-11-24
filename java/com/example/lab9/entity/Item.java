package com.example.lab9.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int price;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "manufacturer_id", nullable = false)
    private Country manufacturer;

    // геттеры/сеттеры, конструкторы
}
