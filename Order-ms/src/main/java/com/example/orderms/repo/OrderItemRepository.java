package com.example.orderms.repo;

import com.example.orderms.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    Optional<OrderItem>findByOrderIdAndProductId(long orderId, long productId);

}
