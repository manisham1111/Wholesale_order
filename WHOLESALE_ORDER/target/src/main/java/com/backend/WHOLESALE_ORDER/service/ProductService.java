package com.backend.WHOLESALE_ORDER.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.Product;

@Service
public interface ProductService {
    Product add(Product p);
    List<Product> getAll();
    Product getById(Long id);
    Product update(Long id, Product p);
}