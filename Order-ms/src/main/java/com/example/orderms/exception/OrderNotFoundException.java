package com.example.orderms.exception;

import com.example.orderms.model.Order;

import java.util.function.Supplier;

public class OrderNotFoundException extends RuntimeException  {
    public OrderNotFoundException(String message) {
        super(message);
    }

}
