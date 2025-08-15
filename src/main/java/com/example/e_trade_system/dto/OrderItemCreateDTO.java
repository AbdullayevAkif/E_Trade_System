package com.example.e_trade_system.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemCreateDTO {

    @NotNull(message = "Zehmet olmasa doldurun")
    Long productId;



    @NotNull(message = "Zehmet olmasa doldurun")
     @Min(value = 1,  message = "min 1 eded sifaris vermek olar")
     @Max(value = 100, message = "max 100 eded sifaris vermek olar")
    Long quantity;


}
