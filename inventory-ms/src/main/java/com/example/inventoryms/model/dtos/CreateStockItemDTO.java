package com.example.inventoryms.model.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateStockItemDTO {
    @NotBlank(message = "product field must not be empty !")
    private Long productId;
    @NotBlank(message = "available quantity must not be empty !")
    private Long availableQty;
    @NotBlank(message = "SKU field must not be empty !")
    private String sku;
}
