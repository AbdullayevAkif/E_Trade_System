package com.example.e_trade_system.repository;

import com.example.e_trade_system.entity.Order;
import com.example.e_trade_system.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

  List<Order> findByOrderStatusOrderByCreatedAtDesc(OrderStatus orderStatus);

  Optional<Order> findByOrderNumber(String orderNumber);

  List<Order> findByUserIdAndOrderStatusOrderByCreatedAtDesc(Long userId, OrderStatus status);

  Long countByUserId(Long userId);
}
