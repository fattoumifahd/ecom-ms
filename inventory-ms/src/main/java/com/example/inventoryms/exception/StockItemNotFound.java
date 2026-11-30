package com.example.inventoryms.exception;

public class StockItemNotFound extends RuntimeException {
    public StockItemNotFound(String message) {
        super(message);
    }
}
