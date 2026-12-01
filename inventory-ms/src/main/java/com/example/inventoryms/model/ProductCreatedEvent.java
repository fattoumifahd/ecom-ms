package com.example.inventoryms.model;


import lombok.ToString;


public record ProductCreatedEvent(Long id, String sku) {
    @Override
    public String toString(){
        return "product-id: " + id + ", sku: " + sku;
    }
}
