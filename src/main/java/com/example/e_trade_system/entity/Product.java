package com.example.e_trade_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;


    @Column(nullable = false)
    Long ownerId;

    @Column(nullable = false)
     @NotBlank(message = "Bos ola bilmez")
    String name;



    @NotNull(message = "Qiymet elave edilmelidir!")
      @DecimalMin(value = "0.0" , inclusive = false , message = "qiymet 0-dan boyuk olmalidir")
      @Column(nullable = false, precision = 10, scale = 2)
    BigDecimal price;

    @Column(columnDefinition = "TEXT")
    String description;


    @Column(nullable = false , name = "say")
    Integer stock;


    @Column(nullable = false)
    @NotBlank(message = "categori bos ola bilmez")
    String category;


    @Column(name = "image.url")
    String image;


    @Column(nullable = false)
    boolean active =true;

    @Column(nullable = false , updatable = false , name = "createdTime")
    LocalDateTime createdTime;

    @Column(name = "updatedAt")
    LocalDateTime updatedTime;


    public Product(String name, BigDecimal price, String description, Integer stock, String category) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
        this.category = category;

    }

    public Product() {

    }

    @PrePersist
    protected void onCreate() {
        createdTime = LocalDateTime.now();
        updatedTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedTime = LocalDateTime.now();
    }



}
