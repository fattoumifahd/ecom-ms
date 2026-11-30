package com.example.inventoryms.service;

import com.example.inventoryms.model.StockItem;
import com.example.inventoryms.model.dtos.CreateStockItemDTO;

public interface IStockItemService {
    void updateStockItemQty(Long stockItemId, Integer quantity);
    StockItem getStockItem(Long stockItemId);
    void createStockItem(CreateStockItemDTO stockItem);
    void deleteStockItem(Long stockItemId);
    StockItem updateStockItem(Long id ,StockItem stockItem);

}
