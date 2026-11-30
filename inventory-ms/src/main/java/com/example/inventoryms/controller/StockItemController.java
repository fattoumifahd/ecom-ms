package com.example.inventoryms.controller;

import com.example.inventoryms.model.StockItem;
import com.example.inventoryms.model.dtos.CreateStockItemDTO;
import com.example.inventoryms.model.dtos.UpdateItemQty;
import com.example.inventoryms.model.response.StockItemCreatedResponse;
import com.example.inventoryms.service.impl.StockItemService;
import com.example.inventoryms.vms.Response;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/api/inventory")
public class StockItemController {
    @Autowired
    private StockItemService stockService;

    @GetMapping("/{id}")
    public ResponseEntity<StockItem> getStockItem(@PathVariable Long id) {
        return ResponseEntity.ok(stockService.getStockItem(id));
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody CreateStockItemDTO createStockItemDTO) {
        stockService.createStockItem(createStockItemDTO);
        return ResponseEntity.ok(StockItemCreatedResponse.builder().message("Stock item has been created").build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQty(@PathVariable Long id, @RequestBody UpdateItemQty updateItemQtyDTO) {
        stockService.updateStockItemQty(id,updateItemQtyDTO.getQty());
        return ResponseEntity.ok("Quantity has been updated !");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deteleStockItem(@PathVariable Long id) {
        stockService.deleteStockItem(id);
        return new ResponseEntity<>(
                Response.builder().message("Stock item has been deleted").build(),
                HttpStatus.OK
        );
    }
}
