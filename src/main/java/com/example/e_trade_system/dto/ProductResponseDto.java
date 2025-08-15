package com.example.e_trade_system.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

    Long id;
    Long ownerId;
    String name;
    BigDecimal price;
    String description;
    Integer stock;
    String category;
    String image;
    boolean active;}