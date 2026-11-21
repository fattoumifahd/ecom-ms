package com.example.orderms.service;

import com.example.orderms.dtos.order.OrderDTO;
import com.example.orderms.model.Order;
import com.example.orderms.model.OrderItem;
import com.example.orderms.model.enums.OrderStatus;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

public interface IOrderService {
    Order getOrderById(Long id);
    void removeItemFromOrder(Long orderId, Long orderItemId);
    void removeItemsFromOrder(Long orderId, List<OrderItem> items);
    void removeOrder(Long id);
    Order updateOrder(OrderDTO orderDTO);
    List<OrderDTO> getAll();
    List<Order> getCustomerOrders(Long costumerId);
    Order getCustomerOrderByOrderNumber(Long customerId, String orderNumber);
    OrderDTO createOrder(OrderDTO orderDTO, Long customerId);
}
