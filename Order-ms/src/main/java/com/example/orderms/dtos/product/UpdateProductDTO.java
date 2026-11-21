package com.example.orderms.dtos.product;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UpdateProductDTO {
    private Double price;
    private String sku;
    private String status;
    private String description;
}
