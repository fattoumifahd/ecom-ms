package com.example.inventoryms.exception;

import com.example.inventoryms.vms.ResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(StockItemNotFound.class)
    public ResponseEntity<?> handleStockItemNotFound(StockItemNotFound stockItemNotFound) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).
                body(
                        ResponseError.builder()
                        .message(stockItemNotFound.getMessage())
                        .status(HttpStatus.NOT_FOUND)
                        .build()
                );
    }
}
