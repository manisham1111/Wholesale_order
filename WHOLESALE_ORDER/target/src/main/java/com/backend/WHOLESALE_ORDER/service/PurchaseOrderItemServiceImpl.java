package com.backend.WHOLESALE_ORDER.service;
import java.util.List;
import java.util.Optional;     
import org.springframework.stereotype.Service;
import com.backend.WHOLESALE_ORDER.model.PurchaseOrderItem;
import com.backend.WHOLESALE_ORDER.repository.PurchaseOrderItemRepo;


@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    private final PurchaseOrderItemRepo repo;

    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo repo) {
        this.repo = repo;
    }

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
        if (item.getPurchaseOrder() == null || item.getProduct() == null) return null;
        return repo.save(item);
    }

    @Override
    public List<PurchaseOrderItem> getAllPurchaseOrderItems() {
        return repo.findAll();
    }

    @Override
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId) {
        return repo.findByPurchaseOrder_PurchaseOrderId(orderId);
    }

    @Override
    public PurchaseOrderItem getPurchaseOrderItemById(Long id) {
        Optional<PurchaseOrderItem> opt = repo.findById(id);
        return opt.orElse(null);
    }
}
