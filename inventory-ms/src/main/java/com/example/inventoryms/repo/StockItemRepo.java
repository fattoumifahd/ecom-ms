package com.example.inventoryms.repo;

import com.example.inventoryms.model.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockItemRepo extends JpaRepository<StockItem, Long> {
    Optional<StockItem> getStockItemByProductId(Long productId);
    boolean existsBySku(String sku);
}
