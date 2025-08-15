package com.example.e_trade_system.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    Long userId;

    @Column(nullable = false , unique = true)
    String orderNumber;

    @Enumerated(EnumType.STRING)
            @Column(nullable = false)
    OrderStatus orderStatus=OrderStatus.PENDING;

    BigDecimal totalAmount;

    String shippingAddress;

    String paymentMethod;

    @OneToMany( mappedBy = "order" , cascade = CascadeType.ALL ,  fetch =  FetchType.LAZY)
    List<OrderItem> orderItems = new ArrayList<>();

    @CreationTimestamp
     @Column(nullable = false, updatable = false , name = "createdTime")
    LocalDateTime createdAt;

    @UpdateTimestamp
            @Column(nullable = false,name = "updatedTime")
    LocalDateTime updatedAt;


}
