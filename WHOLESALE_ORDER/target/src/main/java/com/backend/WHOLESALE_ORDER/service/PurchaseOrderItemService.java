package com.backend.WHOLESALE_ORDER.service;
import java.util.List;

import com.backend.WHOLESALE_ORDER.model.PurchaseOrderItem;

public interface PurchaseOrderItemService {
    PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item);
    List<PurchaseOrderItem> getAllPurchaseOrderItems();
    List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId);
    PurchaseOrderItem getPurchaseOrderItemById(Long id);
}