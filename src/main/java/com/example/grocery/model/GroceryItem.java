package com.example.grocery.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
public class GroceryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private double price;
    private int quantity;
}
