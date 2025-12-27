package com.backend.WHOLESALE_ORDER.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.WHOLESALE_ORDER.model.PurchaseOrderItem;
    
@Repository
public interface PurchaseOrderItemRepo extends JpaRepository<PurchaseOrderItem, Long> {
    List<PurchaseOrderItem> findByPurchaseOrder_PurchaseOrderId(Long orderId);
}
