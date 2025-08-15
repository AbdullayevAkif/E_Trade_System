package com.example.e_trade_system.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateDTO {

    private  Long ownerId;

    @NotBlank(message = "Məhsul adı boş ola bilməz")
    @Size(min = 2, max = 100, message = "Məhsul adı 2-100 simvol arası olmalıdır")
    private String name;

    private String description;

    @NotNull(message = "Qiymət göstərilməlidir")
    @DecimalMin(value = "0.0", inclusive = false, message = "Qiymət sıfırdan böyük olmalıdır")
    private BigDecimal price;

    @NotNull(message = "Stok miqdarı göstərilməlidir")
    @Min(value = 0, message = "Stok miqdarı mənfi ola bilməz")
    private Integer stock;

    @NotBlank(message = "Kateqoriya boş ola bilməz")
    private String category;

    private String imageUrl;


}