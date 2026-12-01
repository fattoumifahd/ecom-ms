package com.example.inventoryms.service.impl;

import com.example.inventoryms.exception.StockItemNotFound;
import com.example.inventoryms.model.ProductCreatedEvent;
import com.example.inventoryms.model.StockItem;
import com.example.inventoryms.model.dtos.CreateStockItemDTO;
import com.example.inventoryms.repo.StockItemRepo;
import com.example.inventoryms.service.IStockItemService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.cfg.MapperBuilder;

import java.util.Optional;

@AllArgsConstructor
@Service

public class StockItemService implements IStockItemService {

    @Autowired
    private StockItemRepo stockItemRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private MapperBuilder mapperBuilder;

    @Override
    public void updateStockItemQty(Long stockItemId, Integer quantity) {
        StockItem stockItem = getStockItem(stockItemId);
        stockItem.setAvailableQty(stockItem.getAvailableQty() + quantity);


    }

    @Override
    public StockItem getStockItem(Long stockItemId) {
        return stockItemRepo.findById(stockItemId).orElseThrow(
                () -> new StockItemNotFound("Stock Item Not Found")
        );
    }

    @Override
    public void createStockItem(CreateStockItemDTO stockItemDTO) {
        StockItem stockItem = modelMapper.map(stockItemDTO, StockItem.class);
        stockItemRepo.save(stockItem);

    }

    @Override
    public void deleteStockItem(Long stockItemId) {
        StockItem item = getStockItem(stockItemId);
        stockItemRepo.delete(item);
    }

    @Override
    public StockItem updateStockItem(Long id, StockItem stockItemDto) {
        StockItem item = getStockItem(id);
        item.setAvailableQty(stockItemDto.getAvailableQty());
        item.setSku(stockItemDto.getSku());
        return stockItemRepo.save(item);
    }
    @Transactional
    @KafkaListener(groupId = "inventory-service" , topics = "product-created")
    void onProductCreated(ProductCreatedEvent event) {
        StockItem stockItem = StockItem.builder()
                .productId(event.id())
                .sku(event.sku())
                .availableQty(Integer.toUnsignedLong(0))
                .reservedQty(Integer.toUnsignedLong(0))
                .build();
        System.out.println(event.toString());
        System.out.println(stockItem.toString());
        if(stockItemRepo.existsBySku(event.sku())) throw new StockItemNotFound("Stock Item Not Found");
        stockItemRepo.save(stockItem);
    }
}
