package com.example.e_trade_system.service;

import com.example.e_trade_system.dto.*;
import com.example.e_trade_system.entity.Order;
import com.example.e_trade_system.entity.OrderItem;
import com.example.e_trade_system.entity.OrderStatus;
import com.example.e_trade_system.entity.Product;
import com.example.e_trade_system.exception.InsufficientStockException;
import com.example.e_trade_system.exception.ProductNotFoundException;
import com.example.e_trade_system.exception.ResourceNotFoundException;
import com.example.e_trade_system.repository.OrderRepository;
import com.example.e_trade_system.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {


    private final OrderRepository orderRepository;

    private final ProductRepository productRepository;

    private final ProductService productService;

    public OrderResponseDTO createOrder(OrderCreateDTO createDTO, Long userId) throws ProductNotFoundException, InsufficientStockException {
        for(OrderItemCreateDTO item : createDTO.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + item.getProductId()));
            if(product.getStock() < item.getQuantity()) {
                throw new InsufficientStockException("Not enough stock for product: " + product.getName());
            }
            product.setStock((int) (product.getStock() - item.getQuantity()));
            productRepository.save(product);
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setOrderNumber(generateOrderNumber());
        order.setShippingAddress(createDTO.getShippingAddress());
        order.setPaymentMethod(createDTO.getPaymentMethod());

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for(OrderItemCreateDTO itemDTO : createDTO.getItems()) {
            ProductResponseDto product = productService.findById(itemDTO.getProductId());
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity()));
            totalAmount = totalAmount.add(subtotal);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            // Use productId from the request to avoid any mapping inconsistencies
            orderItem.setProductId(itemDTO.getProductId());
            orderItem.setProductName(product.getName());
            orderItem.setQuantity(Math.toIntExact(itemDTO.getQuantity()));
            orderItem.setPrice(product.getPrice());
            orderItem.setSubtotal(subtotal);
            orderItems.add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        return convertToResponseDTO(savedOrder);
    }


    public List<OrderResponseDTO> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO getOrderById(Long orderId, Long userId) throws ResourceNotFoundException {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sifariş tapılmadı: " + orderId));
        if (!order.getUserId().equals(userId)) {
            throw new IllegalAccessError("Bu sifarişə giriş icazəniz yoxdur");
        }
        return convertToResponseDTO(order);
    }

    public OrderResponseDTO updateOrderStatus(Long orderId, OrderStatus newStatus) throws ResourceNotFoundException {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sifariş tapılmadı: " + orderId));
        order.setOrderStatus(newStatus);
        return convertToResponseDTO(orderRepository.save(order));
    }

    public void cancelOrder(Long orderId, Long userId) throws ResourceNotFoundException {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sifariş tapılmadı: " + orderId));
        if (!order.getUserId().equals(userId)) {
            throw new IllegalAccessError("Bu sifarişə giriş icazəniz yoxdur");
        }
        if (order.getOrderStatus() != OrderStatus.PENDING && order.getOrderStatus() != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Bu statusda sifariş ləğv edilə bilməz");
        }
        order.setOrderStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    private String generateOrderNumber() {
        return "ORD-" + System.currentTimeMillis();
    }

    private OrderResponseDTO convertToResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setStatus(order.getOrderStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setShippingAddress(order.getShippingAddress());
        dto.setPaymentMethod(order.getPaymentMethod());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());
        dto.setItems(order.getOrderItems().stream()
                .map(this::convertToItemResponseDTO)
                .collect(Collectors.toList()));
        return dto;
    }

    private OrderItemResponseDTO convertToItemResponseDTO(OrderItem item) {
        OrderItemResponseDTO dto = new OrderItemResponseDTO();
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setProductName(item.getProductName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        dto.setSubtotal(item.getSubtotal());
        return dto;
    }
}
