package com.example.orderms.dtos.order;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OrderCreatedResponse {
    public OrderCreatedResponse(OrderDTO orderDTO) {
        this.orderDTO = orderDTO;
        this.message = "Order number " + orderDTO.getOrderNumber() + " has been created";
    }
    private OrderDTO orderDTO;
    private String message;
}
