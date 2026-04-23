package com.demo.ss14_b3.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Scanner;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int stock;
}
