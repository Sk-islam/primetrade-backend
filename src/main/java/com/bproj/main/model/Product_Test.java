package com.bproj.main.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PRODUCTS_TEST")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product_Test {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private Double price;
}
