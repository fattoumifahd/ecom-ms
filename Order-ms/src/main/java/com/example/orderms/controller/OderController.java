package com.example.orderms.controller;

import com.example.orderms.dtos.order.OrderCreatedResponse;
import com.example.orderms.dtos.order.OrderDTO;
import com.example.orderms.dtos.product.ProductDTO;
import com.example.orderms.model.Order;
import com.example.orderms.model.OrderItem;
import com.example.orderms.proxy.ProductProxy;
import com.example.orderms.service.impl.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@AllArgsConstructor
public class OderController {

    @Autowired
    private final ProductProxy productProxy;
    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        return new  ResponseEntity<>(orderService.getAll(), HttpStatus.OK);
    }

    @PostMapping("/create/{customerId}")
    public ResponseEntity<OrderCreatedResponse> createOrder(@PathVariable Long customerId, @RequestBody OrderDTO orderDTO) {
        return new ResponseEntity<>(
                new OrderCreatedResponse(orderService.createOrder(orderDTO, customerId)),
                HttpStatus.CREATED
        );

    }

    @GetMapping("/{customerId}/{orderNumber}")
    public ResponseEntity<Order> getCustomerOrderFilterByOrderNumber(@PathVariable Long customerId, @PathVariable String orderNumber) {
        return new ResponseEntity<>(orderService.getCustomerOrderByOrderNumber(customerId, orderNumber), HttpStatus.OK);
    }

    @PutMapping("/remove-item/{orderId}/")
    public ResponseEntity<?> removeOrderItem(@PathVariable Long orderId, @RequestBody OrderDTO orderDTO) {
        orderService.removeItemsFromOrder(orderId, orderDTO.getItems());
        return ResponseEntity.ok("Order has been Updated");
    }

    @GetMapping("orders/{customerId}")
    public ResponseEntity<List<Order>> getCustomerOrders(@PathVariable Long customerId) {
        return new ResponseEntity<>(orderService.getCustomerOrders(customerId), HttpStatus.OK);
    }

    @DeleteMapping("/remove/{orderId}")
    public ResponseEntity<?> removeOrder(@PathVariable Long orderId) {
        orderService.removeOrder(orderId);
        return ResponseEntity.ok("Order has been Removed");
    }

}
