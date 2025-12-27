package com.backend.WHOLESALE_ORDER.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.Supplier;
import com.backend.WHOLESALE_ORDER.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepo repo;

    public Supplier add(Supplier s) { return repo.save(s); }
    public List<Supplier> getAll() { return repo.findAll(); }
    public Supplier getById(Long id) { return repo.findById(id).orElse(null); }
    public Supplier update(Long id, Supplier s) {
        s.setSupplierId(id);
        return repo.save(s);
    }
}
