package com.backend.WHOLESALE_ORDER.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.Supplier;


@Service
public interface SupplierService {
    Supplier add(Supplier s);
    List<Supplier> getAll();
    Supplier getById(Long id);
    Supplier update(Long id, Supplier s);
}
