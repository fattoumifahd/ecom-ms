package com.example.orderms.repo;

import com.example.orderms.model.Order;
import com.example.orderms.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findOrderByCustomerIdAndOrderNumber(Long customerId, String orderNumber);
}
