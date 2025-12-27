package com.backend.WHOLESALE_ORDER.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.PurchaseOrder;
import com.backend.WHOLESALE_ORDER.repository.PurchaseOrderRepo;


@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo repo;

    public PurchaseOrderServiceImpl(PurchaseOrderRepo repo) {
        this.repo = repo;
    }

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
        if (purchaseOrder.getSupplier() == null) return null;
        return repo.save(purchaseOrder);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        Optional<PurchaseOrder> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {
        PurchaseOrder existing = getPurchaseOrderById(id);
        if (existing == null) return null;
        existing.setOrderNumber(purchaseOrder.getOrderNumber());
        existing.setOrderDate(purchaseOrder.getOrderDate());
        existing.setStatus(purchaseOrder.getStatus());
        existing.setSupplier(purchaseOrder.getSupplier());
        return repo.save(existing);
    }
}
