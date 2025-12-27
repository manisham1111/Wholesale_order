package com.backend.WHOLESALE_ORDER.service;

import java.util.List;

import com.backend.WHOLESALE_ORDER.model.PurchaseOrder;

public interface PurchaseOrderService {
    PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder);
    List<PurchaseOrder> getAllPurchaseOrders();
    PurchaseOrder getPurchaseOrderById(Long id);
    PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder);
}
