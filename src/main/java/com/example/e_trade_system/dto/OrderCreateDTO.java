
package com.example.e_trade_system.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public class OrderCreateDTO {
    
    @NotBlank(message = "Çatdırılma ünvanı boş ola bilməz")
    @Size(min = 10, max = 500, message = "Çatdırılma ünvanı 10-500 simvol arası olmalıdır")
    private String shippingAddress;
    
    @NotBlank(message = "Ödəniş üsulu seçilməlidir")
    private String paymentMethod;
    
    @NotEmpty(message = "Sifariş məhsulsuz ola bilməz")
    @Valid
    private List<OrderItemCreateDTO> items;
    
    public OrderCreateDTO() {}
    
    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public List<OrderItemCreateDTO> getItems() { return items; }
    public void setItems(List<OrderItemCreateDTO> items) { this.items = items; }
}