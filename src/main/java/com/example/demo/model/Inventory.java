package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String subcategory;
    private LocalDate manufacturingDate;
    private LocalDate expiryDate;
    private String specification;
    private BigDecimal price;
    private Integer stock;
    private String model;
    private String seller;
    private String location;
}
