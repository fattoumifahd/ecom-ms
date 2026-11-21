package com.example.orderms.service.impl;

import com.example.orderms.dtos.order.OrderDTO;
import com.example.orderms.exception.InvalidArgumentException;
import com.example.orderms.exception.OrderNotFoundException;
import com.example.orderms.exception.orderItem.ItemNotFoundException;
import com.example.orderms.model.Order;
import com.example.orderms.model.OrderItem;
import com.example.orderms.model.enums.OrderStatus;
import com.example.orderms.repo.OrderItemRepository;
import com.example.orderms.repo.OrderRepository;
import com.example.orderms.service.IOrderService;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class OrderService implements IOrderService {
    @Autowired
    private ModelMapper modelMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public void AddOrder(Order order) {
        orderItemRepository.saveAll(order.getItems());
        orderRepository.save(order);
    }
    public void addOrderItem(OrderItem orderItem) {
        orderItemRepository.save(orderItem);
    }

    @Override
    public List<Order> getCustomerOrders(Long customerId) {
        return orderRepository.findAll().stream()
                .filter( order -> order.getCustomerId().equals(customerId)).toList();
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException("Order not found"));
    }


    @Override
    public void removeItemFromOrder(Long orderId, Long orderItemId) {
        Order order = this.getOrderById(orderId);
        OrderItem itemToRemove = order.getItems().stream()
                .filter(item -> item.getId().equals(orderItemId))
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException("Item not found !"));
        order.getItems().remove(itemToRemove);
    }

    @Override
    public void removeItemsFromOrder(Long orderId, List<OrderItem> orderItems) {
        if(orderItems.isEmpty())
            throw new InvalidArgumentException("Order Items cannot be empty");
        orderItems.forEach(item -> {
            this.removeItemFromOrder(orderId, item.getId());
        });
    }

    @Override
    public void removeOrder(Long id) {
        orderRepository.delete(getOrderById(id));
    }

    @Override
    public Order updateOrder(OrderDTO orderDTO) {
        return modelMapper.map(orderDTO, Order.class);
    }

    @Override
    public List<OrderDTO> getAll() {
        return orderRepository.findAll().stream().map(order -> modelMapper.map(order, OrderDTO.class)).toList();
    }





    @Override
    public Order getCustomerOrderByOrderNumber(Long customerId, String orderNumber) {
        Optional<Order> order = orderRepository.findOrderByCustomerIdAndOrderNumber(customerId, orderNumber);
        if (order.isPresent()) {
            return order.get();
        } else  {
            throw new OrderNotFoundException("Order with number " + orderNumber + "cannot be found");
        }
    }

    @Override
    public OrderDTO createOrder(OrderDTO orderDTO, Long customerId) {
        Order order = modelMapper.map(orderDTO, Order.class);
        order.setCustomerId(customerId);
        order.setItems(orderDTO.getItems());
        String orderNumber = RandomStringUtils.randomAlphanumeric(6);
        order.setOrderNumber(orderNumber);
        order.setStatus(OrderStatus.PENDING);
        orderRepository.save(order);
        return modelMapper.map(order, OrderDTO.class);
    }

}
