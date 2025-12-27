package com.backend.WHOLESALE_ORDER.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.WHOLESALE_ORDER.model.PurchaseOrderItem;
import com.backend.WHOLESALE_ORDER.service.PurchaseOrderItemService;
@RestController
@RequestMapping("/api/purchase-order-items")

public class PurchaseOrderItemController{
    private final PurchaseOrderItemService service;

    public PurchaseOrderItemController(PurchaseOrderItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(@RequestBody PurchaseOrderItem item) {
        PurchaseOrderItem saved = service.addPurchaseOrderItem(item);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<PurchaseOrderItem> getAllPurchaseOrderItems() {
        return service.getAllPurchaseOrderItems();
    }

    @GetMapping("/order/{orderId}")
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(@PathVariable Long orderId) {
        return service.getPurchaseOrderItemsByOrderId(orderId);
    }

    @GetMapping("/{id}")
    public PurchaseOrderItem getPurchaseOrderItemById(@PathVariable Long id) {
        return service.getPurchaseOrderItemById(id);
    }
}
